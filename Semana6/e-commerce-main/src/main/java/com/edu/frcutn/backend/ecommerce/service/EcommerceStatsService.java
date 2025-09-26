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
import com.edu.frcutn.backend.ecommerce.repository.OrderRepository;

import jakarta.persistence.EntityManager;

public class EcommerceStatsService {
    
    public static void parseOrder(String[] campos, EntityManager em) {

        Order order = new  Order(
            Integer.parseInt(campos[0]),
            LocalDate.parse(campos[1]),
            new Customer(campos[2], campos[3]),
            new Product(campos[4], campos[5], campos[6]),
            Integer.parseInt(campos[7]),
            Double.parseDouble(campos[8]),
            Double.parseDouble(campos[9]),
            campos[10],
            campos[11]);

      
        em.getTransaction().begin();
            
        CustomerService.save(order.getCustomer(), em);
        ProductService.save(order.getProduct(), em);

        System.out.println(order);
        System.out.println(em.find(Customer.class, order.getId()));
        if (em.find(Order.class, order.getId()) == null) {
            em.persist(order);
        }

        em.getTransaction().commit();

    }
    
    private static List<Order> getOrdersByYear(EntityManager em, int year) {
        OrderRepository repository = new OrderRepository(em);
        return repository.findByYear(year);
    }

    public static List<Map.Entry<Customer, Double>> getTop5CustomersBySpending(EntityManager em, int year) {
        List<Order> orders = getOrdersByYear(em, year);
        return orders.stream()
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
    }
    
    public static Map<String, Object> getMostSoldCategory(EntityManager em, int year) {
        List<Order> orders = getOrdersByYear(em, year);
        Map.Entry<String, Integer> accumSoldByQuantity  = orders.stream()
        .filter(o -> o.getDate().getYear() == year)
        .collect(Collectors.groupingBy(
            o -> o.getProduct().getCategory(),
            Collectors.summingInt(Order::getQuantity)
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue())
        .orElse(null);
        
        Map.Entry<String, Double> accumSoldByRevenue = orders.stream()
        .filter(o -> o.getDate().getYear() == year)
        .collect(Collectors.groupingBy(
            o -> o.getProduct().getCategory(),
            Collectors.summingDouble(Order::getTotalPrice)
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue())
        .orElse(null);
        
        Map<String, Object> results = new HashMap<>();
        results.put("XCant", accumSoldByQuantity);
        results.put("XRev", accumSoldByRevenue);

        return results;
    }
    
    public static Map<String, Object> getMostSoldProducts(EntityManager em, int year) {
        List<Order> orders = getOrdersByYear(em, year);
        Map.Entry<Product, Integer> accumSoldByQuantity  = orders.stream()
        .filter(o -> o.getDate().getYear() == year && o.isComplited())
        .collect(Collectors.groupingBy(
            Order::getProduct,
            Collectors.summingInt(Order::getQuantity)
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue())
        .orElse(null);
        
        Map.Entry<Product, Double> accumSoldByRevenue = orders.stream()
        .filter(o -> o.getDate().getYear() == year && o.isComplited())
        .collect(Collectors.groupingBy(
            Order::getProduct,
            Collectors.summingDouble(Order::getTotalPrice)
        ))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue())
        .orElse(null);
        
        Map<String, Object> results = new HashMap<String, Object>();
        results.put("XCant", accumSoldByQuantity);
        results.put("XRev", accumSoldByRevenue);

        return results;
    }
    
    public static Map<String, Double> getReturnRateByCategory(EntityManager em, int year) {
        List<Order> orders = getOrdersByYear(em, year);
        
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
        
        Map<String, Double> returnRates = new HashMap<String, Double>();

        ordersXCat.entrySet().stream().forEach(entry -> {
            String cat = entry.getKey();
            Double returnRate = ((double) returnsXCat.get(cat) /  entry.getValue()) * 100;
            returnRates.put(cat, returnRate);
        });
      
        return returnRates;
    }
    
    public static Map.Entry<Customer, Double> getCustomerWithLowestReturnRate(EntityManager em, int year) {
        List<Order> orders = getOrdersByYear(em, year);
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
                Order::getCustomer,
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
                .min(Comparator.comparing(Map.Entry::getValue)).orElse(null);
    }
    
    public static Map<String, Object> getMostUsedPaymentMethod(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public static Map<String, Object> getVipCustomer(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public static Map<String, Double> getCustomerSpendingEvolution(String customerId, int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public static List<Order> filterOrdersByCategory(String category, int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
}