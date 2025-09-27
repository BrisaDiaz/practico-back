package com.edu.frcutn.backend.ecommerce;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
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
                    case 6 -> {
                    }
                    case 7 -> {
                    }
                    case 8 -> {
                    }
                    case 9, 0 -> System.out.println("Saliendo de la aplicación. ¡Hasta luego!");
                       
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                scanner.nextLine();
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
        List<Entry<Customer,Double>> top5;
        top5 = EcommerceStatsService
                .getTop5CustomersBySpending(em, year);

        for (int i = 0; i < top5.size(); i++) {
            Customer customer = top5.get(i).getKey();
            Double totalSpent = top5.get(i).getValue();
            
            System.out.printf("%d.Cliente: %s (ID: %s) - Total Gastado: $%.2f\n",
                i + 1, customer.getName(), customer.getId(), totalSpent);
        }
    }
    
    private static void showCategoriesReport(int year) {
        Map<String, Object> result = EcommerceStatsService.getMostSoldCategory(em, year);
        Map.Entry<String, Integer> byProduct = (Map.Entry<String, Integer>) result.get("XCant");
        Map.Entry<String, Double> byRevenue = (Map.Entry<String, Double>) result.get("XRev");
        
        System.out.println("\n======CATEGORÍA MÁS VENDIDAS======");
        System.out.printf("Categoría con más productos vendidos: %s | Cantidad de productos: %d\n",
                byProduct.getKey(), byProduct.getValue());
        System.out.printf("Categoría con mayor facturación: %s | Facturación total: $%.2f\n",
                byRevenue.getKey(), byRevenue.getValue());
    }
    
    private static void showProductsReport(int year) {
        Map<String, Object> result = EcommerceStatsService.getMostSoldProducts(em, year);
        Map.Entry<Product, Integer> byProduct = (Map.Entry<Product, Integer>) result.get("XCant");
        Map.Entry<Product, Double> byRevenue = (Map.Entry<Product, Double>) result.get("XRev");

        System.out.println("\n======PRODUCTOS MÁS VENDIDAS======");
        System.out.printf("Producto más vendido: %s (ID: %s) | Cantidad de ventas: %d\n",
                byProduct.getKey().getName(), byProduct.getKey().getId(), byProduct.getValue());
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
        Map.Entry<Customer, Double> result = EcommerceStatsService.getCustomerWithLowestReturnRate(em, year);
        
        System.out.println("\n======CLIENTE CON MENOR TASA DE DEVOLUCIONES======");
        System.out.printf("Cliente: %s (ID: %s) | Tasa de devoluciones: %.2f%%\n",
                result.getKey().getName(), result.getKey().getId(), result.getValue());
    }
    
    private static void showPaymentMethodsReport(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    private static void showVipCustomer(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    private static void showCustomerSpendingEvolution(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    private static void filterByCategory(int year) {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    private static void cleanup() {
        throw new UnsupportedOperationException("Método no implementado");
    }
}