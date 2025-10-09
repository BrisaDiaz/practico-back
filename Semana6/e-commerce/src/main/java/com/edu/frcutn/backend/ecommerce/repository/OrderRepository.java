package com.edu.frcutn.backend.ecommerce.repository;

import java.util.List;

import com.edu.frcutn.backend.ecommerce.model.Order;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class OrderRepository implements SimpleRepository<Order> {
    private final EntityManager em;

    public OrderRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Order entity) {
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

    public Order findById(Object id) {
        return em.find(Order.class, id);
    }

    public List<Order> findAll() {
        return em.createQuery("SELECT o FROM Order o", Order.class)
                .getResultList();
    }

    public List<Order> findByYear(int year) {
        return em.createQuery("SELECT o From Order o " +
                "where FUNCTION('YEAR', o.date) = :year",
                Order.class)
                .setParameter("year", year)
                .getResultList();
    }

    public void delete(Order entity) {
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

    public Order update(Order entity) {
        EntityTransaction transaction = em.getTransaction();
        Order updatedOrder = null;
        try {
            em.getTransaction().begin();
            updatedOrder = em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            return updatedOrder;
        }
    };
}
