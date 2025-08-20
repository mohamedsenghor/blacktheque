package dev.black.metier.dao;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    Optional<T> findById(ID id);
    List<T> findAll(int page, int size, String sort);
    T save(T entity);
    T update(T entity);
    void delete(ID id);
}
