package com.example.fafa.controller.computer;

import com.example.fafa.model.Computer;
import javafx.beans.property.SimpleStringProperty;

public class ComputerTableItem {
    private SimpleStringProperty inventoryNumber;
    private SimpleStringProperty name;
    private SimpleStringProperty responsiblePerson;
    private SimpleStringProperty location;
    private Computer computer;

    public ComputerTableItem(Computer computer) {
        this.inventoryNumber = new SimpleStringProperty(computer.getInventoryNumber());
        this.name = new SimpleStringProperty(computer.getName());
        this.responsiblePerson = new SimpleStringProperty(computer.getResponsiblePerson());
        this.location = new SimpleStringProperty(computer.getLocation());
        this.computer = computer;
    }

    public String getInventoryNumber() { return inventoryNumber.get(); }
    public SimpleStringProperty inventoryNumberProperty() { return inventoryNumber; }
    public void setInventoryNumber(String inventoryNumber) { this.inventoryNumber.set(inventoryNumber); }

    public String getName() { return name.get(); }
    public SimpleStringProperty nameProperty() { return name; }
    public void setName(String name) { this.name.set(name); }

    public String getResponsiblePerson() { return responsiblePerson.get(); }
    public SimpleStringProperty responsiblePersonProperty() { return responsiblePerson; }
    public void setResponsiblePerson(String responsiblePerson) { this.responsiblePerson.set(responsiblePerson); }

    public String getLocation() { return location.get(); }
    public SimpleStringProperty locationProperty() { return location; }
    public void setLocation(String location) { this.location.set(location); }

    public Computer getComputer() { return computer; }
    public void setComputer(Computer computer) { this.computer = computer; }
}