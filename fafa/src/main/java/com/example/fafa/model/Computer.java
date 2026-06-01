package com.example.fafa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "computers")
public class Computer {
    @Id
    @Column(name = "computer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer computerId;

    @Column(name = "inventory_number")
    private String inventoryNumber;

    @Column(name = "name")
    private String name;

    @Column(name = "responsible_person")
    private String responsiblePerson;

    @Column(name = "location")
    private String location;

    // Геттеры и сеттеры
    public Integer getComputerId() {
        return computerId;
    }

    public void setComputerId(Integer computerId) {
        this.computerId = computerId;
    }

    public String getInventoryNumber() {
        return inventoryNumber;
    }

    public void setInventoryNumber(String inventoryNumber) {
        if (inventoryNumber != null && !inventoryNumber.isEmpty()) {
            this.inventoryNumber = inventoryNumber;
        } else {
            throw new IllegalArgumentException("Инвентарный номер не должен быть пустым!");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Название компьютера не должно быть пустым!");
        }
    }

    public String getResponsiblePerson() {
        return responsiblePerson;
    }

    public void setResponsiblePerson(String responsiblePerson) {
        if (responsiblePerson != null && !responsiblePerson.isEmpty()) {
            this.responsiblePerson = responsiblePerson;
        } else {
            throw new IllegalArgumentException("Ответственное лицо не должно быть пустым!");
        }
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location != null && !location.isEmpty()) {
            this.location = location;
        } else {
            throw new IllegalArgumentException("Местоположение не должно быть пустым!");
        }
    }

    @Override
    public String toString() {
        return inventoryNumber + " - " + name;
    }
}