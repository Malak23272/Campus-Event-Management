package repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {
    void add(T item);
    Optional<T> findById(int id);
    List<T> findAll();
    boolean exists(int id);
    boolean remove(int id);
}
