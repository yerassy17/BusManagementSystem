package com.example.transport.util;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class DataProcessor<T> {

    public List<T> filter(List<T> data, Predicate<T> condition) {
        return data.stream()
                .filter(condition)
                .collect(Collectors.toList());
    }
}
