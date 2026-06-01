package com.example.fafa.controller.computer;

import com.example.fafa.model.Computer;
import com.example.fafa.service.ComputerService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddEditComputerDialog {
    @FXML
    private TextField inventoryNumberField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField responsiblePersonField;
    @FXML
    private TextField locationField;
    @FXML
    private Label errorLabel;
    @FXML
    private Button okButton;

    private Stage dialogStage;
    private Computer computer;

    void add() {
        try {
            if (inventoryNumberField.getText().isEmpty()) {
                throw new IllegalArgumentException("Введите инвентарный номер");
            }
            if (nameField.getText().isEmpty()) {
                throw new IllegalArgumentException("Введите название");
            }
            if (responsiblePersonField.getText().isEmpty()) {
                throw new IllegalArgumentException("Введите ответственное лицо");
            }
            if (locationField.getText().isEmpty()) {
                throw new IllegalArgumentException("Введите местоположение");
            }

            computer = new Computer();
            computer.setInventoryNumber(inventoryNumberField.getText());
            computer.setName(nameField.getText());
            computer.setResponsiblePerson(responsiblePersonField.getText());
            computer.setLocation(locationField.getText());

            new ComputerService().save(computer);
            dialogStage.close();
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
            computer.setInventoryNumber(inventoryNumberField.getText());
            computer.setName(nameField.getText());
            computer.setResponsiblePerson(responsiblePersonField.getText());
            computer.setLocation(locationField.getText());

            new ComputerService().update(computer);
            dialogStage.close();
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    public void setEditDialogStage(Stage dialogStage, Computer computer) {
        this.computer = computer;
        this.dialogStage = dialogStage;

        inventoryNumberField.setText(computer.getInventoryNumber());
        nameField.setText(computer.getName());
        responsiblePersonField.setText(computer.getResponsiblePerson());
        locationField.setText(computer.getLocation());

        okButton.setOnAction((ActionEvent ww) -> edit());
    }
}