package com.example.fafa.controller.performance;

import com.example.fafa.model.ComponentType;
import com.example.fafa.model.Computer;
import com.example.fafa.model.PerformanceMeasurement;
import com.example.fafa.service.ComponentTypeService;
import com.example.fafa.service.ComputerService;
import com.example.fafa.service.PerformanceMeasurementService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AddEditPerformanceDialog implements Initializable {
    @FXML
    private ComboBox<ComponentType> componentTypeField;
    @FXML
    private ComboBox<Computer> computerField;
    @FXML
    private Label errorLabel;
    @FXML
    private TextField loadValueField;
    @FXML
    private TextField measurementTimeField;
    @FXML
    private Button okButton;

    private Stage dialogStage;
    private PerformanceMeasurement performanceMeasurement;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Загружаем данные для комбобоксов
        List<ComponentType> componentTypes = new ComponentTypeService().findAll();
        componentTypeField.getItems().addAll(FXCollections.observableList(componentTypes));

        List<Computer> computers = new ComputerService().findAll();
        computerField.getItems().addAll(FXCollections.observableList(computers));
    }

    private void add() {
        try {
            if (componentTypeField.getValue() == null) {
                throw new IllegalArgumentException("Выберите тип компонента");
            }
            if (computerField.getValue() == null) {
                throw new IllegalArgumentException("Выберите компьютер");
            }
            if (loadValueField.getText().isEmpty()) {
                throw new IllegalArgumentException("Введите значение нагрузки");
            }
            if (measurementTimeField.getText().isEmpty()) {
                throw new IllegalArgumentException("Введите время измерения");
            }

            PerformanceMeasurement performanceMeasurement = new PerformanceMeasurement();
            performanceMeasurement.setComponentType(componentTypeField.getValue());
            performanceMeasurement.setComputer(computerField.getValue());
            performanceMeasurement.setLoadValue(Double.parseDouble(loadValueField.getText()));
            performanceMeasurement.setMeasurementTime(measurementTimeField.getText());

            new PerformanceMeasurementService().save(performanceMeasurement);
            dialogStage.close();
        } catch (NumberFormatException e) {
            errorLabel.setText("Значение нагрузки должно быть числом");
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    void edit() {
        try {
            performanceMeasurement.setComponentType(componentTypeField.getValue());
            performanceMeasurement.setComputer(computerField.getValue());
            performanceMeasurement.setLoadValue(Double.parseDouble(loadValueField.getText()));
            performanceMeasurement.setMeasurementTime(measurementTimeField.getText());

            new PerformanceMeasurementService().update(performanceMeasurement);
            dialogStage.close();
        } catch (NumberFormatException e) {
            errorLabel.setText("Значение нагрузки должно быть числом");
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    public void setAddDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
        okButton.setOnAction((www) -> add());
    }

    public void setEditDialogStage(Stage dialogStage, PerformanceMeasurement performanceMeasurement) {
        this.performanceMeasurement = performanceMeasurement;
        this.dialogStage = dialogStage;

        componentTypeField.setValue(performanceMeasurement.getComponentType());
        computerField.setValue(performanceMeasurement.getComputer());
        loadValueField.setText(String.valueOf(performanceMeasurement.getLoadValue()));
        measurementTimeField.setText(performanceMeasurement.getMeasurementTime());

        okButton.setOnAction((www) -> edit());
    }
}