package com.edu.frcutn.backend.ecommerce.repository;

import com.edu.frcutn.backend.ecommerce.model.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CustomerRepository implements SimpleRepository {
    private final EntityManager em;

    
    public CustomerRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public void save(Object entity) {
        // EntityTransaction transaction = em.getTransaction();
        try {
            // em.getTransaction().begin();
            em.persist(entity);
            // em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            // if (transaction.isActive()) {
            //     transaction.rollback();
            // }
        }
    }

    @Override
    public Customer findById(Object id) {
        return em.find(Customer.class, id);
    }
    
    @Override
    public void delete(Object entity) {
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

    @Override
    public void update(Object entity) {
        EntityTransaction transaction = em.getTransaction();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        }
    };
}
