package com.edu.frcutn.backend.ecommerce.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Order {
    private Integer id;
    private LocalDate date;
    private Customer customer;
    private Product product;
    private Integer quantity;
    private Double unitPrice;
    private Double totalPrice;
    private String paymentMethod;
    private String status;
   
    
    public Order() {
        throw new UnsupportedOperationException("Método no implementado");
    }
    
    public double getDiscountApplied() {
        Double descuento = this.totalPrice - (this.quantity * this.unitPrice);
        if (descuento <= 0)
            return 0f;

        return descuento;
    }
    
    public boolean isReturned() {
        return "Returned".equals(this.status);
    }
}