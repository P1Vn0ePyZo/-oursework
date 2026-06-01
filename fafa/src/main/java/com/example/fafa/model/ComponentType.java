package com.example.fafa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "component_types")
public class ComponentType {
    @Id
    @Column(name = "component_type_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer componentTypeId;

    @Column(name = "name")
    private String name;

    @Column(name = "unit_of_measure")
    private String unitOfMeasure;

    @Column(name = "critical_threshold")
    private Double criticalThreshold;

    // Геттеры и сеттеры
    public Integer getComponentTypeId() {
        return componentTypeId;
    }

    public void setComponentTypeId(Integer componentTypeId) {
        this.componentTypeId = componentTypeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Название типа компонента не должно быть пустым!");
        }
    }

    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        if (unitOfMeasure != null && !unitOfMeasure.isEmpty()) {
            this.unitOfMeasure = unitOfMeasure;
        } else {
            throw new IllegalArgumentException("Единица измерения не должна быть пустой!");
        }
    }

    public Double getCriticalThreshold() {
        return criticalThreshold;
    }

    public void setCriticalThreshold(Double criticalThreshold) {
        if (criticalThreshold != null && criticalThreshold > 0) {
            this.criticalThreshold = criticalThreshold;
        } else {
            throw new IllegalArgumentException("Критический порог должен быть положительным числом!");
        }
    }

    @Override
    public String toString() {
        return name + " (" + unitOfMeasure + ")";
    }
}