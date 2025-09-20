package com.edu.frcutn.backend.ecommerce.util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.edu.frcutn.backend.ecommerce.model.Order;
import com.edu.frcutn.backend.ecommerce.service.EcommerceStatsService;

public class CsvParser {
    
    public static List<Order> parseOrders() {
        Path path = Path.of("src/main/resources/files/orders.csv");
        try {
            return Files.lines(path)
            .map(line -> line.split(","))
            .skip(1)
            .map(EcommerceStatsService::parseOrders)
            .toList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
}