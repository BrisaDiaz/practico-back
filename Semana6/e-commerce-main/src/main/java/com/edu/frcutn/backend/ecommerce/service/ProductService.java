package com.edu.frcutn.backend.ecommerce.service;

import com.edu.frcutn.backend.ecommerce.model.Product;

import jakarta.persistence.EntityManager;

public class ProductService {
    public static Product findById(String productId, EntityManager em) {
        return em.find(Product.class, productId);
    }

    public static void save(Product product, EntityManager em) {
        if (ProductService.findById(product.getId(), em) == null) {
            em.persist(product);
        }
    }
}
