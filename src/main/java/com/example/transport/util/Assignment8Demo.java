package com.example.transport.util;

import com.example.transport.dao.BusDAO;
import com.example.transport.domain.Bus;

import java.util.List;

public class Assignment8Demo {

    public static void run() {

        BusDAO dao = new BusDAO();
        List<Bus> buses = dao.findAll();

        DataProcessor<Bus> processor = new DataProcessor<>();

        List<Bus> bigBuses = processor.filter(
                buses,
                b -> b.getCapacity() > 50
        );

        bigBuses.forEach(System.out::println);
    }
}
