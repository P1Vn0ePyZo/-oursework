package com.example.fafa.controller.componenttype;

import com.example.fafa.model.ComponentType;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

public class ComponentTypeTableItem {
    private SimpleStringProperty name;
    private SimpleStringProperty unitOfMeasure;
    private SimpleDoubleProperty criticalThreshold;
    private ComponentType componentType;

    public ComponentTypeTableItem(ComponentType componentType) {
        this.name = new SimpleStringProperty(componentType.getName());
        this.unitOfMeasure = new SimpleStringProperty(componentType.getUnitOfMeasure());
        this.criticalThreshold = new SimpleDoubleProperty(componentType.getCriticalThreshold());
        this.componentType = componentType;
    }

    // Getters and Setters for name
    public String getName() {
        return name.get();
    }

    public SimpleStringProperty nameProperty() {
        return name;
    }

    public void setName(String name) {
        this.name.set(name);
    }

    // Getters and Setters for unitOfMeasure
    public String getUnitOfMeasure() {
        return unitOfMeasure.get();
    }

    public SimpleStringProperty unitOfMeasureProperty() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure.set(unitOfMeasure);
    }

    // Getters and Setters for criticalThreshold
    public double getCriticalThreshold() {
        return criticalThreshold.get();
    }

    public SimpleDoubleProperty criticalThresholdProperty() {
        return criticalThreshold;
    }

    public void setCriticalThreshold(double criticalThreshold) {
        this.criticalThreshold.set(criticalThreshold);
    }

    // Getter and Setter for componentType
    public ComponentType getComponentType() {
        return componentType;
    }

    public void setComponentType(ComponentType componentType) {
        this.componentType = componentType;
    }
}