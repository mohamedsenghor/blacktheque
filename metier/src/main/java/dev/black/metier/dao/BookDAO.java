package dev.black.metier.dao;

import dev.black.metier.dto.BookSearchRequestDto;
import dev.black.metier.entity.Book;
import java.util.List;
import java.util.Optional;

public interface BookDAO {
    Optional<Book> findById(Long id);
    Optional<Book> findByIsbn(String isbn);
    List<Book> findAll(int page, int size, String sort, String title, String author, String genre);
    Book save(Book book);
    Book update(Book book);
    void delete(Long id);
    boolean existsByIsbn(String isbn);
    boolean isBookAvailable(String isbn);
    boolean existsById(Long id);
}
