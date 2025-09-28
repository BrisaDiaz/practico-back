package com.edu.frcutn.backend.ecommerce;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.edu.frcutn.backend.ecommerce.model.Customer;
import com.edu.frcutn.backend.ecommerce.model.Product;
import com.edu.frcutn.backend.ecommerce.service.EcommerceStatsService;
import com.edu.frcutn.backend.ecommerce.util.CsvParser;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class MenuApp {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static EntityManager em;
    
    public static void main(String[] args) {
        try {
            
            em = Persistence
            .createEntityManagerFactory("ecommerce-pu")
            .createEntityManager();
            
            CsvParser.parseOrders(em);
            showMainMenu();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    private static void showMainMenu() {
        int option;
        do {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1. Top 5 clientes que más gastaron en un año");
            System.out.println("2. Categorías más vendidas en un año");
            System.out.println("3. Productos más vendidos en un año");  
            System.out.println("4. Tasa de devolución por categoría en un año");
            System.out.println("5. Cliente con la tasa de devolución más baja en un año");
            System.out.println("6. Método de pago más utilizado en un año");
            System.out.println("7. Cliente VIP en un año");
            System.out.println("8. Evolución del gasto de un cliente en un año");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();

            try {
                switch (option) {
                    case 1 -> showTop5Customers(selectYear());
                    case 2 -> showCategoriesReport(selectYear());
                    case 3 -> showProductsReport(selectYear());
                    case 4 -> showReturnRatesReport(selectYear());
                    case 5 -> showLowestReturnRateCustomer(selectYear());
                    case 6 -> showPaymentMethodsReport(selectYear());
                    case 7 -> showVipCustomer(selectYear());
                    case 8 -> showCustomerSpendingEvolution(selectYear());
                    case 9, 0 -> cleanup();
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                scanner.nextLine();
                cleanup();
                option = -1;
            }

        } while (option != 0);
    }

    private static int selectYear() {
        System.out.print("Ingrese el año (YYYY): ");
        return scanner.nextInt();
    }

    private static void showTop5Customers(int year) {
        System.out.println("\n======TOP 5 CLIENTES CON MAYOR GASTO TOTAL======");
        List<Map<String, Object>> top5 = EcommerceStatsService.getTop5CustomersBySpending(em, year);

        for (int i = 0; i < top5.size(); i++) {
            Customer customer = (Customer) top5.get(i).get("customerName");
            Double totalSpending = (double) top5.get(i).get("totalSpending");
            System.out.printf("%d.Cliente: %s (ID: %s) - Total Gastado: $%.2f\n",
                i + 1, customer.getName(), customer.getId(), totalSpending);
        }
    }

    private static void showCategoriesReport(int year) {
        Map<String, Object> result = EcommerceStatsService.getMostSoldCategory(em, year);
        Map.Entry<String, Integer> bySales = (Map.Entry<String, Integer>) result.get("maxSalesCategory");
        Map.Entry<String, Double> byRevenue = (Map.Entry<String, Double>) result.get("maxInvoiceCategory");

        System.out.println("\n======CATEGORÍA MÁS VENDIDAS======");
        System.out.printf("Categoría con más productos vendidos: %s | Cantidad de productos: %d\n",
                bySales.getKey(), bySales.getValue());
        System.out.printf("Categoría con mayor facturación: %s | Facturación total: $%.2f\n",
                byRevenue.getKey(), byRevenue.getValue());
    }

    private static void showProductsReport(int year) {
        Map<String, Object> result = EcommerceStatsService.getMostSoldProducts(em, year);
        Map.Entry<Product, Integer> bySales = (Map.Entry<Product, Integer>) result.get("maxSalesProduct");
        Map.Entry<Product, Double> byRevenue = (Map.Entry<Product, Double>) result.get("maxInvoiceProduct");

        System.out.println("\n======PRODUCTOS MÁS VENDIDOS======");
        System.out.printf("Producto más vendido: %s (ID: %s) | Cantidad de ventas: %d\n",
                bySales.getKey().getName(), bySales.getKey().getId(), bySales.getValue());
        System.out.printf("Producto con mayor facturación: %s (ID: %s) | Facturación total: $%.2f\n",
                byRevenue.getKey().getName(), byRevenue.getKey().getId(), byRevenue.getValue());
    }

    private static void showReturnRatesReport(int year) {
        System.out.println("\n======TASA DE DEVOLUCIONES POR CATEGORÍA======");
        Map<String, Double> returnRates = EcommerceStatsService.getReturnRateByCategory(em, year);

        for (Map.Entry<String, Double> entry : returnRates.entrySet()) {
            System.out.printf("Categoría: %s | Tasa de devoluciones: %.2f%%\n",
                entry.getKey(), entry.getValue()
            );
        }
    }

    private static void showLowestReturnRateCustomer(int year) {
        Map<String,Object> result = EcommerceStatsService.getCustomerWithLowestReturnRate(em, year);
        System.out.println("\n======CLIENTE CON MENOR TASA DE DEVOLUCIONES======");
        Customer customer = (Customer) result.get("customer");
        Double returnRate = (double) result.get("returnRate");
        System.out.printf("Cliente: %s (ID: %s) | Tasa de devoluciones: %.2f%%\n",
                customer.getName(), customer.getId(), returnRate);
    }

    private static void showPaymentMethodsReport(int year) {
        Map<String, Object> result = EcommerceStatsService.getMostUsedPaymentMethod(em, year);
        String paymentMethod = (String) result.get("paymentMethod");
        Double usedPercentage = (double) result.get("usedPercentage");
        System.out.println("\n======MÉTODO DE PAGO MÁS UTILIZADO======");
        System.out.printf("Método de pago: %s | Porcentaje de uso: %.2f%%\n",
                paymentMethod, usedPercentage);
    }

    private static void showVipCustomer(int year) {
        Map<String, Object> result = EcommerceStatsService.getVipCustomer(em, year);
        Customer vipCustomer = (Customer) result.get("vipCustomer");
        Double averageTicket = (double) result.get("averageTicket");
        System.out.println("\n======CLIENTE VIP======");
        System.out.printf("Cliente: %s (ID: %s) | Ticket promedio: $%.2f\n",
                vipCustomer.getName(), vipCustomer.getId(), averageTicket);
    }

    private static void showCustomerSpendingEvolution(int year) {
        System.out.print("Ingrese el ID del cliente: ");
        String customerId = scanner.next();
        Map<String, Double> result = EcommerceStatsService.getCustomerSpendingEvolution(em, customerId, year);

        System.out.println("\n======EVOLUCIÓN DE GASTOS DEL CLIENTE=====");
        for(Map.Entry<String, Double> entry : result.entrySet()){
            System.out.printf("Mes: %s | Gastos: $%.2f\n",
                entry.getKey(), entry.getValue());
        }
    }

    private static void filterByCategory(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }

    private static void cleanup() {
        em.close();
        scanner.close();
    }
}