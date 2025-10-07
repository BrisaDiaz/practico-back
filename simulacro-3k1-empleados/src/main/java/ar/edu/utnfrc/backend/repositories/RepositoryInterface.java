package ar.edu.utnfrc.backend.repositories;

import java.util.List;

public interface RepositoryInterface<T> {
    public T findById(Integer id);
    public List<T> findAll();
    public T save(T entity);
    public T update(T entity);
    public void delete(Integer id);
}
