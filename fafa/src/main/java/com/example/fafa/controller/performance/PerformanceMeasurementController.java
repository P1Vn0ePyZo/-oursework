package com.example.fafa.controller.performance;

import com.example.fafa.BankApp;
import com.example.fafa.model.PerformanceMeasurement;
import com.example.fafa.service.PerformanceMeasurementService;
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

public class PerformanceMeasurementController {
    private List<PerformanceMeasurement> performanceMeasurements;
    private ObservableList<PerformanceMeasurementTableItem> performanceObservable;

    @FXML
    private TableColumn<PerformanceMeasurementTableItem, Number> measurementIdColumn;
    @FXML
    private TableColumn<PerformanceMeasurementTableItem, String> componentTypeNameColumn;
    @FXML
    private TableColumn<PerformanceMeasurementTableItem, String> computerNameColumn;
    @FXML
    private TableColumn<PerformanceMeasurementTableItem, Number> loadValueColumn;
    @FXML
    private TableColumn<PerformanceMeasurementTableItem, String> measurementTimeColumn;
    @FXML
    private TableView<PerformanceMeasurementTableItem> performanceTable;

    @FXML
    void btnPerformanceMeasurements(ActionEvent event) {
        updateList();
    }

    @FXML
    void btnComputers(ActionEvent event) {
        BankApp.primaryStage.setScene(BankApp.computers);
    }

    @FXML
    void btnComponentTypes(ActionEvent event) {
        BankApp.primaryStage.setScene(BankApp.componentTypes);
    }

    @FXML
    void powerOff(ActionEvent event) {
        BankApp.primaryStage.close();
    }

    @FXML
    void addPerformance(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(BankApp.class.getResource("add-edit-performance-dialog.fxml"));
            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(BankApp.primaryStage);
            dialogStage.setMinWidth(400);
            dialogStage.setScene(new Scene(loader.load()));
            dialogStage.setTitle("Добавить измерение производительности");
            AddEditPerformanceDialog controller = loader.getController();
            controller.setAddDialogStage(dialogStage);
            dialogStage.showAndWait();
            updateList();
        } catch (IOException e) {
            System.out.println("Ошибка открытия окна: " + e.getMessage());
        }
    }

    @FXML
    void editPerformance(ActionEvent event) {
        PerformanceMeasurementTableItem selectedItem = performanceTable.getSelectionModel().getSelectedItem();
        int selectedIndex = performanceTable.getSelectionModel().getSelectedIndex();
        if (selectedIndex != -1 && selectedItem != null) {
            try {
                FXMLLoader loader = new FXMLLoader(BankApp.class.getResource("add-edit-performance-dialog.fxml"));
                Stage dialogStage = new Stage();
                dialogStage.initModality(Modality.WINDOW_MODAL);
                dialogStage.initOwner(BankApp.primaryStage);
                dialogStage.setMinWidth(400);
                dialogStage.setScene(new Scene(loader.load()));
                dialogStage.setTitle("Редактировать измерение производительности");
                AddEditPerformanceDialog controller = loader.getController();
                controller.setEditDialogStage(dialogStage, selectedItem.getPerformanceMeasurement());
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
    void deletePerformance(ActionEvent event) {
        PerformanceMeasurementTableItem currentItem = performanceTable.getSelectionModel().getSelectedItem();
        int currentItemId = performanceTable.getSelectionModel().getSelectedIndex();
        if (currentItemId != -1) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Подтверждение удаления");
            alert.setHeaderText("Удаление записи");
            alert.setContentText("Вы действительно хотите удалить измерение с ID \"" + currentItem.getMeasurementId() + "\"?");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                new PerformanceMeasurementService().delete(currentItem.getPerformanceMeasurement());
                performanceTable.getItems().remove(currentItemId);
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Предупреждение");
            alert.setContentText("Выберите запись в таблице для удаления");
            alert.showAndWait();
        }
    }

    @FXML
    void updatePerformances(ActionEvent event) {
        updateList();
    }

    private void updateList() {
        try {
            performanceMeasurements = new PerformanceMeasurementService().findAll();
            performanceObservable.clear();
            if (performanceMeasurements != null) {
                for (PerformanceMeasurement measurement : performanceMeasurements) {
                    performanceObservable.add(new PerformanceMeasurementTableItem(measurement));
                }
            }
            performanceTable.refresh();
        } catch (Exception e) {
            System.err.println("Ошибка в updateList():");
            e.printStackTrace();
        }
    }

    public void initialize() {
        measurementIdColumn.setCellValueFactory(new PropertyValueFactory<>("measurementId"));
        componentTypeNameColumn.setCellValueFactory(new PropertyValueFactory<>("componentTypeName"));
        computerNameColumn.setCellValueFactory(new PropertyValueFactory<>("computerName"));
        loadValueColumn.setCellValueFactory(new PropertyValueFactory<>("loadValue"));
        measurementTimeColumn.setCellValueFactory(new PropertyValueFactory<>("measurementTime"));

        performanceObservable = FXCollections.observableArrayList();
        performanceTable.setItems(performanceObservable);
        updateList();
    }
}