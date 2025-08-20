package dev.black.metier.dao;

import dev.black.metier.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserDAO {
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    List<User> findAll(int page, int size, String sort, String firstName, String lastName, String email);
    User save(User user);
    User update(User user);
    void delete(Long id);
    boolean existsByEmail(String email);

    boolean existsById(Long id);
}
