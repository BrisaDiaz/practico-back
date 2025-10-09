package com.edu.frcutn.backend.ecommerce.repository;

public interface SimpleRepository<T> {
    public void save(T entity);
    public T findById(Object id);
    public void delete(T entity);
    public T update(T entity);
}
