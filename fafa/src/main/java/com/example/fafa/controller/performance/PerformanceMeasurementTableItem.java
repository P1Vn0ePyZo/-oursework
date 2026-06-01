package com.example.fafa.controller.performance;

import com.example.fafa.model.PerformanceMeasurement;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;

public class PerformanceMeasurementTableItem {
    private SimpleLongProperty measurementId;
    private SimpleStringProperty componentTypeName;
    private SimpleStringProperty computerName;
    private SimpleDoubleProperty loadValue;
    private SimpleStringProperty measurementTime;
    private PerformanceMeasurement performanceMeasurement;

    public PerformanceMeasurementTableItem(PerformanceMeasurement performanceMeasurement) {
        this.measurementId = new SimpleLongProperty(performanceMeasurement.getMeasurementId());
        this.componentTypeName = new SimpleStringProperty(performanceMeasurement.getComponentType().getName());
        this.computerName = new SimpleStringProperty(performanceMeasurement.getComputer().getName());
        this.loadValue = new SimpleDoubleProperty(performanceMeasurement.getLoadValue());
        this.measurementTime = new SimpleStringProperty(performanceMeasurement.getMeasurementTime());
        this.performanceMeasurement = performanceMeasurement;
    }

    // Getters and Setters for measurementId
    public long getMeasurementId() {
        return measurementId.get();
    }

    public SimpleLongProperty measurementIdProperty() {
        return measurementId;
    }

    public void setMeasurementId(long measurementId) {
        this.measurementId.set(measurementId);
    }

    // Getters and Setters for componentTypeName
    public String getComponentTypeName() {
        return componentTypeName.get();
    }

    public SimpleStringProperty componentTypeNameProperty() {
        return componentTypeName;
    }

    public void setComponentTypeName(String componentTypeName) {
        this.componentTypeName.set(componentTypeName);
    }

    // Getters and Setters for computerName
    public String getComputerName() {
        return computerName.get();
    }

    public SimpleStringProperty computerNameProperty() {
        return computerName;
    }

    public void setComputerName(String computerName) {
        this.computerName.set(computerName);
    }

    // Getters and Setters for loadValue
    public double getLoadValue() {
        return loadValue.get();
    }

    public SimpleDoubleProperty loadValueProperty() {
        return loadValue;
    }

    public void setLoadValue(double loadValue) {
        this.loadValue.set(loadValue);
    }

    // Getters and Setters for measurementTime
    public String getMeasurementTime() {
        return measurementTime.get();
    }

    public SimpleStringProperty measurementTimeProperty() {
        return measurementTime;
    }

    public void setMeasurementTime(String measurementTime) {
        this.measurementTime.set(measurementTime);
    }

    // Getter and Setter for performanceMeasurement
    public PerformanceMeasurement getPerformanceMeasurement() {
        return performanceMeasurement;
    }

    public void setPerformanceMeasurement(PerformanceMeasurement performanceMeasurement) {
        this.performanceMeasurement = performanceMeasurement;
    }
}