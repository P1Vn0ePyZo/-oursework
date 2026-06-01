package com.example.fafa.service;

import com.example.fafa.model.Computer;
import com.example.fafa.repository.ComputerDao;
import java.util.List;

public class ComputerService {
    private ComputerDao computerDao = new ComputerDao();

    public ComputerService() {
    }

    public List<Computer> findAll() {
        return computerDao.findAll();
    }

    public Computer findOne(final long id) {
        return computerDao.findOne(id);
    }

    public void save(final Computer entity) {
        if (entity == null)
            return;
        computerDao.save(entity);
    }

    public void update(final Computer entity) {
        if (entity == null)
            return;
        computerDao.update(entity);
    }

    public void delete(final Computer entity) {
        if (entity == null)
            return;
        computerDao.delete(entity);
    }

    public void deleteById(final Long id) {
        if (id == null)
            return;
        computerDao.deleteById(id);
    }
}