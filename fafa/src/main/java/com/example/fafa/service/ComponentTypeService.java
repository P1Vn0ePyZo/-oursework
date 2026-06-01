package com.example.fafa.service;

import com.example.fafa.model.ComponentType;
import com.example.fafa.repository.ComponentTypeDao;
import java.util.List;

public class ComponentTypeService {
    private ComponentTypeDao componentTypeDao = new ComponentTypeDao();

    public ComponentTypeService() {
    }

    public List<ComponentType> findAll() {
        return componentTypeDao.findAll();
    }

    public ComponentType findOne(final long id) {
        return componentTypeDao.findOne(id);
    }

    public void save(final ComponentType entity) {
        if (entity == null)
            return;
        componentTypeDao.save(entity);
    }

    public void update(final ComponentType entity) {
        if (entity == null)
            return;
        componentTypeDao.update(entity);
    }

    public void delete(final ComponentType entity) {
        if (entity == null)
            return;
        componentTypeDao.delete(entity);
    }

    public void deleteById(final Long id) {
        if (id == null)
            return;
        componentTypeDao.deleteById(id);
    }
}