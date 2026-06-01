package com.example.fafa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "performance_measurements")
public class PerformanceMeasurement {
    @Id
    @Column(name = "measurement_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer measurementId;

    @ManyToOne
    @JoinColumn(name = "component_type_id")
    private ComponentType componentType;

    @ManyToOne
    @JoinColumn(name = "computer_id")
    private Computer computer;

    @Column(name = "load_value")
    private Double loadValue;

    @Column(name = "measurement_time")
    private String measurementTime;

    // Геттеры и сеттеры
    public Integer getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(Integer measurementId) {
        this.measurementId = measurementId;
    }

    public ComponentType getComponentType() {
        return componentType;
    }

    public void setComponentType(ComponentType componentType) {
        if (componentType != null) {
            this.componentType = componentType;
        } else {
            throw new IllegalArgumentException("Тип компонента должен быть выбран!");
        }
    }

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        if (computer != null) {
            this.computer = computer;
        } else {
            throw new IllegalArgumentException("Компьютер должен быть выбран!");
        }
    }

    public Double getLoadValue() {
        return loadValue;
    }

    public void setLoadValue(Double loadValue) {
        if (loadValue != null && loadValue >= 0) {
            this.loadValue = loadValue;
        } else {
            throw new IllegalArgumentException("Значение нагрузки должно быть неотрицательным числом!");
        }
    }

    public String getMeasurementTime() {
        return measurementTime;
    }

    public void setMeasurementTime(String measurementTime) {
        if (measurementTime != null && !measurementTime.isEmpty()) {
            this.measurementTime = measurementTime;
        } else {
            throw new IllegalArgumentException("Время измерения не может быть пустым!");
        }
    }

    @Override
    public String toString() {
        return "Измерение #" + measurementId + ": " + componentType.getName() + " = " + loadValue + " " + componentType.getUnitOfMeasure();
    }
}