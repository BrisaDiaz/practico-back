package com.edu.frcutn.backend.ecommerce.service;

import com.edu.frcutn.backend.ecommerce.model.Customer;
import com.edu.frcutn.backend.ecommerce.model.Order;
import com.edu.frcutn.backend.ecommerce.model.Product;
import com.edu.frcutn.backend.ecommerce.repository.OrderRepository;

import java.time.format.TextStyle;

import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Locale;

public class EcommerceStatsService {
    public static void parseOrder(String[] campos, EntityManager em) {

        Order order = new Order(
                Integer.parseInt(campos[0]),
                LocalDate.parse(campos[1]),
                new Customer(campos[2], campos[3], new ArrayList<>()),
                new Product(campos[4], campos[5], campos[6], new ArrayList<>()),
                Integer.parseInt(campos[7]),
                Double.parseDouble(campos[8]),
                Double.parseDouble(campos[9]),
                campos[10],
                campos[11]);

        CustomerService.save(order.getCustomer(), em);
        ProductService.save(order.getProduct(), em);
        save(em, order);
    }

    private static void save(EntityManager em, Order order){
        OrderRepository repository = new OrderRepository(em);
        if (repository.findById(order.getId()) == null) {
            repository.save(order);
        }
    }

    private static List<Order> filterOrdersByYear(EntityManager em, int year) {
            OrderRepository repository = new OrderRepository(em);
            return repository.findByYear(year);
    }
    private static List<Order> filterOrdersCompletedByYear(EntityManager em, int year) {
        OrderRepository repository = new OrderRepository(em);
        return repository.findByYear(year).stream().filter(Order::isCompleted).toList();
    }

    public static List<Map<String, Object>> getTop5CustomersBySpending(EntityManager em, int year) {
        return filterOrdersCompletedByYear(em, year)
                .stream()
                .collect(
                        Collectors.groupingBy(
                        Order::getCustomer,
                        Collectors.summingDouble(Order::getTotalPrice)))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Customer, Double>comparingByValue().reversed()) // reverse() para ordenar de mayor a menor
                .limit(5)
                .map(entry -> {
                    Map<String, Object> result = new LinkedHashMap<>();
                    result.put("customerName", entry.getKey());
                    result.put("totalSpending", entry.getValue());
                    return result;
                })
                .toList();
    }

    public static Map<String, Object> getMostSoldCategory(EntityManager em, int year) {
        List<Order> orders = filterOrdersCompletedByYear(em, year);

        Map.Entry<String, Double> maxInvoiceCategory = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                o -> o.getProduct().getCategory(),
                                Collectors.summingDouble(Order::getTotalPrice)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue().reversed).orElse(null);

        Map.Entry<String, Integer> maxSalesCategory = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                o -> o.getProduct().getCategory(),
                                Collectors.summingInt(Order::getQuantity)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()).orElse(null);

        Map<String, Object> results = new HashMap<>();
        results.put("maxInvoiceCategory", maxInvoiceCategory);
        results.put("maxSalesCategory", maxSalesCategory);

        return results;
    }

    public static Map<String, Object> getMostSoldProducts(EntityManager em, int year) {
        List<Order> orders = filterOrdersCompletedByYear(em, year);

        Map.Entry<Product, Double> maxInvoiceProduct = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                o -> o.getProduct(),
                                Collectors.summingDouble(Order::getTotalPrice)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()).orElse(null);

        Map.Entry<Product, Integer> maxSalesProduct = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                o -> o.getProduct(),
                                Collectors.summingInt(Order::getQuantity)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()).orElse(null);

        Map<String, Object> results = new HashMap<>();
        results.put("maxInvoiceProduct", maxInvoiceProduct);
        results.put("maxSalesProduct", maxSalesProduct);

        return results;
    }

    public static Map<String, Double> getReturnRateByCategory(EntityManager em, int year) {
        List<Order> orders = filterOrdersByYear(em, year);
        Map<String, Long> categoriesReturns = orders
                .stream()
                .filter(Order::isReturned)
                .collect(
                        Collectors.groupingBy(
                                o -> o.getProduct().getCategory(),
                                Collectors.counting()));

        Map<String, Long> totalOrders = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                o -> o.getProduct().getCategory(),
                                Collectors.counting()));

        Map<String, Double> results = new HashMap<>();

        for (Map.Entry<String, Long> entry : totalOrders.entrySet()) {
            Long returns = categoriesReturns.get(entry.getKey());
            Long total = entry.getValue();
            Double returnsRate = (returns / (double) total) * 100;

            results.put(entry.getKey(), returnsRate);
        }
        return results;
    }

    public static Map<String, Object> getCustomerWithLowestReturnRate(EntityManager em, int year) {
        List<Order> orders = filterOrdersByYear(em, year);

        Map<Customer, Long> customersReturns = orders
                .stream()
                .filter(Order::isReturned)
                .collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.counting()));

        Map<Customer, Long> customerTotalOrders = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.counting()));

        Map<Customer, Double> customersReturnRates = new HashMap<>();

        for (Map.Entry<Customer, Long> entry : customerTotalOrders.entrySet()) {
            Long returns = customersReturns.get(entry.getKey());
            Long totals = entry.getValue();

            if (totals >= 5) {
                Double returnsRate = (returns / (double) totals) * 100;
                customersReturnRates.put(entry.getKey(), returnsRate);
            }
        }
        Map.Entry<Customer, Double> minReturningRate = customersReturnRates
                .entrySet()
                .stream()
                .min(Map.Entry.comparingByValue())
                .orElse(null);

        Map<String, Object> result = new HashMap<>();
        result.put("customer", minReturningRate.getKey());
        result.put("returnRate", minReturningRate.getValue());

        return result;
    }

    public static Map<String, Object> getMostUsedPaymentMethod(EntityManager em, int year) {
        List<Order> orders = filterOrdersByYear(em, year);
        Map.Entry<String, Long> mostUsedPaymentMethod = orders
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Order::getPaymentMethod,
                                Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        Double percentage = (mostUsedPaymentMethod.getValue() / (double) orders.size()) * 100;

        Map<String, Object> result = new HashMap<>();
        result.put("paymentMethod", mostUsedPaymentMethod.getKey());
        result.put("usedPercentage", percentage);

        return result;
    }

    public static Map<String, Object> getVipCustomer(EntityManager em, int year) {
        List<Order> orders = filterOrdersCompletedByYear(em, year);

        Map<Customer, Long> customersCompleted = orders
                .stream()
                .filter(Order::isCompleted)
                .collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.counting()));

        Map<Customer, Double> customersTotalSpending = orders
                .stream()
                .filter(Order::isCompleted)
                .collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(Order::getTotalPrice)));

        Map<Customer, Double> customersAverageTicket = new HashMap<>();

        for (Map.Entry<Customer, Long> entry : customersCompleted.entrySet()) {
            Double totalSpending = customersTotalSpending.get(entry.getKey());
            Long completed = entry.getValue();

            Double averageTicket = (totalSpending / (double) completed) * 100;
            customersAverageTicket.put(entry.getKey(), averageTicket);
        }

        Map.Entry<Customer, Double> maxAverageTicket = customersAverageTicket
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        Map<String, Object> result = new HashMap<>();
        result.put("vipCustomer", maxAverageTicket.getKey());
        result.put("averageTicket", maxAverageTicket.getValue());

        return result;
    }

    public static Map<String, Double> getCustomerSpendingEvolution(EntityManager em, String customerId, int year) {
        List<Map.Entry<Integer, Double>> monthlySpending = filterOrdersCompletedByYear(em, year)
                .stream()
                .filter(o -> o.getCustomer().getId().equals(customerId))
                .collect(
                        Collectors.groupingBy(
                                o -> o.getDate().getMonthValue(),
                                Collectors.summingDouble(Order::getTotalPrice)))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .toList();

        Map<String, Double> results = new LinkedHashMap<>();

        for (Map.Entry<Integer, Double> entry : monthlySpending) {
            String monthName = Month.of(entry.getKey()).getDisplayName(TextStyle.FULL, Locale.getDefault());
            results.put(monthName, entry.getValue());

        }

        return results;
    }

    public static List<Order> filterOrdersByCategory(EntityManager em, String category, int year) {
        return filterOrdersByYear(em, year)
                .stream()
                .filter(o -> o.getProduct().getCategory().equals(category))
                .toList();
    }
}
