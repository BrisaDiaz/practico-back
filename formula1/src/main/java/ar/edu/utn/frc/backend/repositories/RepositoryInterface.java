package ar.edu.utn.frc.backend.repositories;

import java.util.List;

public interface RepositoryInterface<T, K> {
    public T getById(K id);
    public List<T> getAll();
    public List<T> getByYear(int year);
    public void save(T entity);
    public T update(T entity);
    public T delete(K id);
}
