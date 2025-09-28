package com.edu.frcutn.backend.ecommerce.repository;

import java.util.List;

import com.edu.frcutn.backend.ecommerce.model.Customer;
import com.edu.frcutn.backend.ecommerce.model.Order;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CustomerRepository implements SimpleRepository<Customer> {
    private final EntityManager em;

    public CustomerRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Customer entity) {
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

    public Customer findById(Object id) {
        return em.find(Customer.class, id);
    }

    public List<Customer> findAll() {
        return em.createQuery("SELECT e FROM Customer e", Customer.class)
                .getResultList();
    }
    
    public void delete(Customer entity) {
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

    public Customer update(Customer entity) {
        EntityTransaction transaction = em.getTransaction();
        Customer updatedCustomer = null;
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
            return updatedCustomer;
        }
    };
}
