package ar.edu.utn.frc.restaurantes.repositories;

import java.util.List;

public interface RepositoryInterface<T> {
    public T findById(Integer id);
    public List<T> findAll();
    public void save(T entity);
    public T update(T entity);
    public void delete(Integer id);
}
