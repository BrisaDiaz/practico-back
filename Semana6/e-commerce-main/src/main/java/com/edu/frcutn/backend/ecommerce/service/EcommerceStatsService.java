package com.edu.frcutn.backend.ecommerce.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.edu.frcutn.backend.ecommerce.model.Customer;
import com.edu.frcutn.backend.ecommerce.model.Order;
import com.edu.frcutn.backend.ecommerce.model.Product;

public class EcommerceStatsService {
    
    public static Order parseOrders(String[] campos) {
        
        return new Order(
            Integer.parseInt(campos[0]),
            LocalDate.parse(campos[1]),
            new Customer(campos[2], campos[3]),
            new Product(campos[4], campos[5], campos[6]),
            Integer.parseInt(campos[7]),
            Double.parseDouble(campos[8]),
            Double.parseDouble(campos[9]),      
            campos[10],
            campos[11]
        );
    }

    public static List<Map.Entry<Customer, Double>> getTop5CustomersBySpending(List<Order> orders, int year) {
        List<Map.Entry<Customer, Double>> acumSpent = orders.stream()
                .filter(o -> o.getDate().getYear() == year)
                .collect(
                        Collectors.groupingBy(
                        Order::getCustomer,
                        Collectors.summingDouble(Order::getTotalPrice)               
                    )
                )
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Customer, Double>comparingByValue().reversed())
                .limit(5)
                .toList();
        return acumSpent;
    }
    
    public static Map<String, Object> getMostSoldCategory(List<Order> orders, int year) {
        Map.Entry<String, Integer> accumSoldByQuantity  = orders.stream()
        .filter(o -> o.getDate().getYear() == year)
        .collect(Collectors.groupingBy(
            o -> o.getProduct().getCategory(),
            Collectors.summingInt(Order::getQuantity)
        ))
        .entrySet()
        .stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
        .findFirst().orElse(null);
        
        Map.Entry<String, Double> accumSoldByRevenue = orders.stream()
        .filter(o -> o.getDate().getYear() == year)
        .collect(Collectors.groupingBy(
            o -> o.getProduct().getCategory(),
            Collectors.summingDouble(Order::getTotalPrice)
        ))
        .entrySet()
        .stream()
        .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .findFirst()
        .orElse(null);
        
        Map<String, Object> results = new HashMap();
        results.put("XCant", accumSoldByQuantity);
        results.put("XRev", accumSoldByRevenue);

        return results;
    }
    
    public static Map<String, Object> getMostSoldProducts(List<Order> orders, int year) {
        Map.Entry<Product, Integer> accumSoldByQuantity  = orders.stream()
        .filter(o -> o.getDate().getYear() == year)
        .collect(Collectors.groupingBy(
            o -> o.getProduct(),
            Collectors.summingInt(Order::getQuantity)
        ))
        .entrySet()
        .stream()
        .sorted(Map.Entry.<Product, Integer>comparingByValue().reversed())
        .findFirst().orElse(null);
        
        Map.Entry<Product, Double> accumSoldByRevenue = orders.stream()
        .filter(o -> o.getDate().getYear() == year)
        .collect(Collectors.groupingBy(
            o -> o.getProduct(),
            Collectors.summingDouble(Order::getTotalPrice)
        ))
        .entrySet()
        .stream()
        .sorted(Map.Entry.<Product, Double>comparingByValue().reversed())
        .findFirst()
        .orElse(null);
        
        Map<String, Object> results = new HashMap();
        results.put("XCant", accumSoldByQuantity);
        results.put("XRev", accumSoldByRevenue);

        return results;
    }
    
    public static Map<String, Double> getReturnRateByCategory(List<Order> orders, int year) {
        Map<String, Long> returnsXCat = orders.stream()
        .filter(o -> (o.getDate().getYear() == year) && o.isReturned())
        .collect(
            Collectors.groupingBy(
                o -> o.getProduct().getCategory(),
                Collectors.counting()
            )
        );
        Map<String, Long> ordersXCat = orders.stream()
        .filter(o -> (o.getDate().getYear() == year) && !o.isReturned())
        .collect(
            Collectors.groupingBy(
                o -> o.getProduct().getCategory(),
                Collectors.counting()
            )
        );
        
        Map<String, Double> returnRates = new HashMap();

        ordersXCat.entrySet().stream().forEach(entry -> {
            String cat = entry.getKey();
            Double returnRate = ((double) returnsXCat.get(cat) /  entry.getValue()) * 100;
            returnRates.put(cat, returnRate);
        });
      
        return returnRates;
    }
    
    public static Map.Entry<Customer, Double> getCustomerWithLowestReturnRate(List<Order> orders, int year) {
         Map<Customer, Long> returnsXCostumer = orders.stream()
        .filter(o -> (o.getDate().getYear() == year) && o.isReturned())
        .collect(
            Collectors.groupingBy(
                o -> o.getCustomer(),
                Collectors.counting()
            )
        );
        Map<Customer, Long> ordersXCostumer = orders.stream()
        .filter(o -> (o.getDate().getYear() == year) && !o.isReturned())
        .collect(
            Collectors.groupingBy(
                o -> o.getCustomer(),
                Collectors.counting()
            )
        );
        
        Map<Customer, Double> returnRates = new HashMap();

        ordersXCostumer.entrySet().stream().forEach(entry -> {
            if (entry.getValue() >= 5) {
                Customer customer= entry.getKey();
                Double returnRate = ((double) returnsXCostumer.get(customer) /  entry.getValue()) * 100;
                returnRates.put(customer, returnRate);
            }
        });

        return returnRates.entrySet().stream()
                .sorted(Comparator.comparing(Map.Entry::getValue)).findFirst().orElse(null);
        
      
    }
    
    public static Map<String, Object> getMostUsedPaymentMethod(List<Order> orders, int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public static Map<String, Object> getVipCustomer(List<Order> orders, int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public static Map<String, Double> getCustomerSpendingEvolution(List<Order> orders, String customerId, int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public static List<Order> filterOrdersByCategory(List<Order> orders, String category, int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
}