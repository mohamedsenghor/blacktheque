package dev.black.metier.mapper;

import dev.black.metier.dto.BookCreateRequestDto;
import dev.black.metier.dto.BookDto;
import dev.black.metier.dto.BookResponseDto;
import dev.black.metier.dto.BookUpdateRequestDto;
import dev.black.metier.entity.Book;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class BookMapper {

    private BookMapper() {
    }

    public static BookDto toDto(Book entity) {
        if (entity == null) return null;
        return new BookDto(
                entity.getId(),
                entity.getIsbn(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getGenre(),
                entity.getPublicationYear(),
                entity.getPrice()
        );
    }

    public static BookResponseDto toResponseDto(Book entity) {
        if (entity == null) return null;
        return new BookResponseDto(
                entity.getId(),
                entity.getIsbn(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getGenre(),
                entity.getPublicationYear(),
                entity.getPrice()
        );
    }

    public static Book toEntity(BookDto dto) {
        if (dto == null) return null;
        Book book = new Book();
        book.setId(dto.getId());
        return getBook(book, dto.getIsbn(), dto.getTitle(), dto.getAuthor(), dto.getGenre(), dto.getPublicationYear(), dto.getPrice(), dto);
    }

    private static Book getBook(Book book, String isbn, String title, String author, String genre, Integer publicationYear, BigDecimal price, BookDto dto) {
        book.setIsbn(isbn);
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setPublicationYear(publicationYear);
        book.setPrice(price);
        return book;
    }

    public static Book toEntity(BookCreateRequestDto dto) {
        if (dto == null) return null;
        Book book = new Book();
        return getBook(book, dto.getIsbn(), dto.getTitle(), dto.getAuthor(), dto.getGenre(), dto.getPublicationYear(), dto.getPrice(), dto);
    }

    private static Book getBook(Book book, String isbn, String title, String author, String genre, Integer publicationYear, BigDecimal price, BookCreateRequestDto dto) {
        book.setIsbn(isbn);
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setPublicationYear(publicationYear);
        book.setPrice(price);
        return book;
    }

    public static void updateEntityFromDto(BookUpdateRequestDto dto, Book entity) {
        if (dto == null || entity == null) return;
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getAuthor() != null) entity.setAuthor(dto.getAuthor());
        if (dto.getGenre() != null) entity.setGenre(dto.getGenre());
        if (dto.getPublicationYear() != null) entity.setPublicationYear(dto.getPublicationYear());
        if (dto.getPrice() != null) entity.setPrice(dto.getPrice());
    }

    public static List<BookDto> toDtoList(List<Book> entities) {
        if (entities == null) return null;
        return entities.stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }

    public static List<Book> toEntityList(List<BookDto> dtos) {
        if (dtos == null) return null;
        return dtos.stream()
                .map(BookMapper::toEntity)
                .collect(Collectors.toList());
    }
}
