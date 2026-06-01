package com.example.fafa.controller.computer;

import com.example.fafa.BankApp;
import com.example.fafa.model.Computer;
import com.example.fafa.service.ComputerService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class ComputerController {
    private List<Computer> computers;
    private ObservableList<ComputerTableItem> computersObservable;

    @FXML
    private TableColumn<ComputerTableItem, String> inventoryNumberColumn;
    @FXML
    private TableColumn<ComputerTableItem, String> nameColumn;
    @FXML
    private TableColumn<ComputerTableItem, String> responsiblePersonColumn;
    @FXML
    private TableColumn<ComputerTableItem, String> locationColumn;
    @FXML
    private TableView<ComputerTableItem> computersTable;

    @FXML
    void btnPerformanceMeasurements(ActionEvent event) {
        BankApp.primaryStage.setScene(BankApp.performanceMeasurements);
    }

    @FXML
    void btnComputers(ActionEvent event) {
        updateList();
    }

    @FXML
    void btnComponentTypes(ActionEvent event) {
        BankApp.primaryStage.setScene(BankApp.componentTypes);
    }

    @FXML
    void btnOff(ActionEvent event) {
        BankApp.primaryStage.close();
    }

    @FXML
    void btnAddComputer(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(BankApp.class.getResource("add-edit-computer-dialog.fxml"));
            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(BankApp.primaryStage);
            dialogStage.setMinWidth(400);
            dialogStage.setScene(new Scene(loader.load()));
            dialogStage.setTitle("Добавить компьютер");
            AddEditComputerDialog controller = loader.getController();
            controller.setAddDialogStage(dialogStage);
            dialogStage.showAndWait();
            updateList();
        } catch (IOException e) {
            System.out.println("Ошибка открытия окна: " + e.getMessage());
        }
    }

    @FXML
    void btnEditComputer(ActionEvent event) {
        ComputerTableItem currentItem = computersTable.getSelectionModel().getSelectedItem();
        int currentItemId = computersTable.getSelectionModel().getSelectedIndex();
        if (currentItemId != -1) {
            try {
                FXMLLoader loader = new FXMLLoader(BankApp.class.getResource("add-edit-computer-dialog.fxml"));
                Stage dialogStage = new Stage();
                dialogStage.initModality(Modality.WINDOW_MODAL);
                dialogStage.initOwner(BankApp.primaryStage);
                dialogStage.setMinWidth(400);
                dialogStage.setScene(new Scene(loader.load()));
                dialogStage.setTitle("Редактировать компьютер");
                AddEditComputerDialog controller = loader.getController();
                controller.setEditDialogStage(dialogStage, currentItem.getComputer());
                dialogStage.showAndWait();
                updateList();
            } catch (IOException e) {
                System.out.println("Ошибка открытия окна: " + e.getMessage());
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Предупреждение");
            alert.setContentText("Выберите запись в таблице для редактирования");
            alert.showAndWait();
        }
    }

    @FXML
    void btnDeleteComputer(ActionEvent event) {
        ComputerTableItem currentItem = computersTable.getSelectionModel().getSelectedItem();
        int currentItemId = computersTable.getSelectionModel().getSelectedIndex();
        if (currentItemId != -1) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Подтверждение удаления");
            alert.setHeaderText("Удаление записи");
            alert.setContentText("Вы действительно хотите удалить \"" + currentItem.getName() + "\"?");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                new ComputerService().delete(currentItem.getComputer());
                computersTable.getItems().remove(currentItemId);
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Предупреждение");
            alert.setContentText("Выберите запись в таблице для удаления");
            alert.showAndWait();
        }
    }

    @FXML
    void btnUpdateComputers(ActionEvent event) {
        updateList();
    }

    private void updateList() {
        try {
            computers = new ComputerService().findAll();
            computersObservable.clear();
            if (computers != null) {
                for (Computer computer : computers) {
                    computersObservable.add(new ComputerTableItem(computer));
                }
            }
            computersTable.refresh();
        } catch (Exception e) {
            System.err.println("Ошибка в updateList():");
            e.printStackTrace();
        }
    }

    public void initialize() {
        inventoryNumberColumn.setCellValueFactory(new PropertyValueFactory<>("inventoryNumber"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        responsiblePersonColumn.setCellValueFactory(new PropertyValueFactory<>("responsiblePerson"));
        locationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));

        computersObservable = FXCollections.observableArrayList();
        computersTable.setItems(computersObservable);
        updateList();
    }
}