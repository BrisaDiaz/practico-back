package com.edu.frcutn.backend.ecommerce.repository;

public interface SimpleRepository {
    public void save(Object entity);
    public Object findById(Object id);
    public void delete(Object entity);
    public void update(Object entity);
}
