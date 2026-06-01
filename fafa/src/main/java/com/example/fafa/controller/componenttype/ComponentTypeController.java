package com.example.fafa.controller.componenttype;

import com.example.fafa.BankApp;
import com.example.fafa.model.ComponentType;
import com.example.fafa.service.ComponentTypeService;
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

public class ComponentTypeController {
    private List<ComponentType> componentTypes;

    @FXML
    private Button btnComputers;
    @FXML
    private TableColumn<?, ?> criticalThresholdColumn;
    @FXML
    private Button btnPerformanceMeasurements;
    @FXML
    private TableView<ComponentTypeTableItem> componentTypesTable;
    @FXML
    private Button btnComponentTypes;
    @FXML
    private TableColumn<?, ?> nameColumn;
    @FXML
    private TableColumn<?, ?> unitOfMeasureColumn;

    private ObservableList<ComponentTypeTableItem> componentTypesObservable;

    @FXML
    void btnAddComponentType(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(BankApp.class.getResource("add-edit-component-type-dialog.fxml"));
            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(BankApp.primaryStage);
            dialogStage.setMinWidth(400);
            dialogStage.setScene(new Scene(loader.load()));
            dialogStage.setTitle("Добавить тип компонента");
            AddEditComponentTypeDialog controller = loader.getController();
            controller.setAddDialogStage(dialogStage);
            dialogStage.showAndWait();
            updateList();
        } catch (IOException e) {
            System.out.println("Ошибка открытия окна: " + e.getMessage());
        }
    }

    @FXML
    void btnDeleteComponentType(ActionEvent event) {
        ComponentTypeTableItem currentItem = componentTypesTable.getSelectionModel().getSelectedItem();
        int currentItemId = componentTypesTable.getSelectionModel().getSelectedIndex();
        if (currentItemId != -1) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Подтверждение удаления");
            alert.setHeaderText("Удаление записи");
            alert.setContentText("Вы действительно хотите удалить \"" + currentItem.getName() + "\"?");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                new ComponentTypeService().delete(currentItem.getComponentType());
                componentTypesTable.getItems().remove(currentItemId);
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Предупреждение");
            alert.setContentText("Выберите запись в таблице для удаления");
            alert.showAndWait();
        }
    }

    @FXML
    void btnEditComponentType(ActionEvent event) {
        ComponentTypeTableItem currentItem = componentTypesTable.getSelectionModel().getSelectedItem();
        int currentItemId = componentTypesTable.getSelectionModel().getSelectedIndex();
        if (currentItemId != -1) {
            try {
                FXMLLoader loader = new FXMLLoader(BankApp.class.getResource("add-edit-component-type-dialog.fxml"));
                Stage dialogStage = new Stage();
                dialogStage.initModality(Modality.WINDOW_MODAL);
                dialogStage.initOwner(BankApp.primaryStage);
                dialogStage.setMinWidth(400);
                dialogStage.setScene(new Scene(loader.load()));
                dialogStage.setTitle("Редактировать тип компонента");
                AddEditComponentTypeDialog controller = loader.getController();
                controller.setEditDialogStage(dialogStage, currentItem.getComponentType());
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
    void btnPerformanceMeasurements(ActionEvent event) {
        BankApp.primaryStage.setScene(BankApp.performanceMeasurements);
    }

    @FXML
    void btnOff(ActionEvent event) {
        BankApp.primaryStage.close();
    }

    @FXML
    void btnUpdateComponentTypes(ActionEvent event) {
        updateList();
    }

    public void updateList() {
        try {
            componentTypes = new ComponentTypeService().findAll();
            componentTypesObservable.clear();
            if (componentTypes != null) {
                for (ComponentType componentType : componentTypes) {
                    componentTypesObservable.add(new ComponentTypeTableItem(componentType));
                }
            }
            componentTypesTable.refresh();
        } catch (Exception e) {
            System.err.println("Ошибка в updateList():");
            e.printStackTrace();
        }
    }

    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        unitOfMeasureColumn.setCellValueFactory(new PropertyValueFactory<>("unitOfMeasure"));
        criticalThresholdColumn.setCellValueFactory(new PropertyValueFactory<>("criticalThreshold"));

        componentTypesObservable = FXCollections.observableArrayList();
        componentTypesTable.setItems(componentTypesObservable);
        updateList();
    }

    public void btnComputers(ActionEvent actionEvent) {
        BankApp.primaryStage.setScene(BankApp.computers);
    }
}