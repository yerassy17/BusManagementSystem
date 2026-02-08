package com.example.transport.service;

import com.example.transport.dao.BusDAO;
import com.example.transport.domain.Bus;
import java.util.List;

public class BusService {

    private final BusDAO busDAO = new BusDAO();

    public List<Bus> getAllBuses() {
        // Проверьте в BusDAO: если метод называется getAll(), исправьте findAll на getAll
        return busDAO.findAll();
    }

    public void addBus(String number, int capacity, String route) {
        busDAO.addBus(number, capacity, route);
    }

    public void updateCapacity(int id, int capacity) {
        busDAO.updateCapacity(id, capacity);
    }

    public void updateNumber(int id, String number) {
        busDAO.updateNumber(id, number);
    }

    public void updateRoute(int id, String route) {
        busDAO.updateRoute(id, route);
    }

    public void deleteBus(int id) {
        busDAO.deleteBus(id);
    }
}