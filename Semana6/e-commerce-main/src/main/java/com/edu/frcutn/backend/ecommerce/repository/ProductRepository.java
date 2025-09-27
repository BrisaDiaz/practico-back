package com.edu.frcutn.backend.ecommerce.repository;

import com.edu.frcutn.backend.ecommerce.model.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class ProductRepository implements SimpleRepository<Product> {
    private final EntityManager em;

    public ProductRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Product entity) {
        EntityTransaction transaction = em.getTransaction();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        }
    }

    public Product findById(Object id) {
        return em.find(Product.class, id);
    }

    public void delete(Product entity) {
        EntityTransaction transaction = em.getTransaction();
        try {
            em.getTransaction().begin();
            em.remove(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        }
    };

    public Product update(Product entity) {
        EntityTransaction transaction = em.getTransaction();
        Product updatedProduct = null;
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            return updatedProduct;
        }
    };
}
