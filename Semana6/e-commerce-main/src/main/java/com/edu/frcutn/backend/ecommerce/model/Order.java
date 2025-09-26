package com.edu.frcutn.backend.ecommerce.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "ORDERS")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    @Column(name="order_id")
    private int id;
    private LocalDate date;
    @ManyToOne(fetch= FetchType.LAZY)
    private Customer customer;
    @ManyToOne(fetch= FetchType.LAZY)
    private Product product;
    private Integer quantity;
    @Column(name="unit_price")
    private Double unitPrice;
    @Column(name="total_price")
    private Double totalPrice;
    @Column(name="payment_method")
    private String paymentMethod;
    private String status;
   
    public double getDiscountApplied() {
        Double descuento = this.totalPrice - (this.quantity * this.unitPrice);
        if (descuento <= 0)
            return 0f;

        return descuento;
    }
    
    public boolean isReturned() {
        return "Returned".equals(this.status);
    }
    public boolean isComplited() {
        return "Completed".equals(this.status);
    }
}