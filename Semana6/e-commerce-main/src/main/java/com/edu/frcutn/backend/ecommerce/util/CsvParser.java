package com.edu.frcutn.backend.ecommerce.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.edu.frcutn.backend.ecommerce.service.EcommerceStatsService;

import jakarta.persistence.EntityManager;

public class CsvParser {
    
    public static void parseOrders(EntityManager em) {
        Path path = Path.of("src/main/resources/files/orders.csv");
        try {

            Files.lines(path)
            .skip(1)
            .limit(1000)
            .map(line -> line.split(","))
            .forEach(line -> EcommerceStatsService.parseOrder(line, em));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}