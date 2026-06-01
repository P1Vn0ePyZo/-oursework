package com.example.fafa.service;

import com.example.fafa.model.PerformanceMeasurement;
import com.example.fafa.repository.PerformanceMeasurementDao;
import java.util.List;

public class PerformanceMeasurementService {
    private PerformanceMeasurementDao performanceMeasurementDao = new PerformanceMeasurementDao();

    public PerformanceMeasurementService() {
    }

    public List<PerformanceMeasurement> findAll() {
        return performanceMeasurementDao.findAll();
    }

    public PerformanceMeasurement findOne(final long id) {
        return performanceMeasurementDao.findOne(id);
    }

    public void save(final PerformanceMeasurement entity) {
        if (entity == null)
            return;
        performanceMeasurementDao.save(entity);
    }

    public void update(final PerformanceMeasurement entity) {
        if (entity == null)
            return;
        performanceMeasurementDao.update(entity);
    }

    public void delete(final PerformanceMeasurement entity) {
        if (entity == null)
            return;
        performanceMeasurementDao.delete(entity);
    }

    public void deleteById(final Long id) {
        if (id == null)
            return;
        performanceMeasurementDao.deleteById(id);
    }
}