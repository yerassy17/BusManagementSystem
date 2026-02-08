package com.example.transport;

import com.example.transport.domain.Bus;
import org.junit.jupiter.api.Test;
import com.example.transport.util.DataProcessor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DataProcessorTest {

    @Test
    void filterBusesByCapacity() {

        List<Bus> buses = List.of(
                new Bus("A1", 30, "1"),
                new Bus("B2", 60, "2"),
                new Bus("C3", 80, "3")
        );

        DataProcessor<Bus> processor = new DataProcessor<>();

        List<Bus> result = processor.filter(
                buses,
                b -> b.getCapacity() > 50
        );

        assertEquals(2, result.size());
    }
}
