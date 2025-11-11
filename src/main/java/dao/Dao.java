package dao;

import model.Excursion;

import java.util.List;
import java.util.Optional;

// T = Type
// K = Key
public interface Dao<T,K> {
    K create(T t);
    Optional<T> findById(K id);
    List<T> findAll();
// CONSULTAR
    List<Excursion> findAll(String query);

    boolean update(T t);
    boolean delete(K id);
}
