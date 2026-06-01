package com.example.fafa.controller.componenttype;

import com.example.fafa.model.ComponentType;
import com.example.fafa.service.ComponentTypeService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddEditComponentTypeDialog {
    @FXML
    private TextField nameField;
    @FXML
    private TextField unitOfMeasureField;
    @FXML
    private TextField criticalThresholdField;
    @FXML
    private Label errorLabel;
    @FXML
    private Button okButton;

    private Stage dialogStage;
    private ComponentType componentType;

    void add() {
        try {
            if (nameField.getText().isEmpty()) {
                throw new IllegalArgumentException("Нужно заполнить поле \"Название\"");
            }
            if (unitOfMeasureField.getText().isEmpty()) {
                throw new IllegalArgumentException("Нужно заполнить поле \"Единица измерения\"");
            }
            if (criticalThresholdField.getText().isEmpty()) {
                throw new IllegalArgumentException("Нужно заполнить поле \"Критический порог\"");
            }

            componentType = new ComponentType();
            componentType.setName(nameField.getText());
            componentType.setUnitOfMeasure(unitOfMeasureField.getText());
            componentType.setCriticalThreshold(Double.parseDouble(criticalThresholdField.getText()));

            new ComponentTypeService().save(componentType);
            dialogStage.close();
        } catch (NumberFormatException e) {
            errorLabel.setText("Критический порог должен быть числом");
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    public void setAddDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
        okButton.setOnAction((ActionEvent ww) -> add());
    }

    void edit() {
        try {
            componentType.setName(nameField.getText());
            componentType.setUnitOfMeasure(unitOfMeasureField.getText());
            componentType.setCriticalThreshold(Double.parseDouble(criticalThresholdField.getText()));

            new ComponentTypeService().update(componentType);
            dialogStage.close();
        } catch (NumberFormatException e) {
            errorLabel.setText("Критический порог должен быть числом");
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    public void setEditDialogStage(Stage dialogStage, ComponentType componentType) {
        this.componentType = componentType;
        this.dialogStage = dialogStage;

        nameField.setText(componentType.getName());
        unitOfMeasureField.setText(componentType.getUnitOfMeasure());
        criticalThresholdField.setText(String.valueOf(componentType.getCriticalThreshold()));

        okButton.setOnAction((ActionEvent ww) -> edit());
    }
}