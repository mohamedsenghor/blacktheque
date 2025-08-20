package dev.black.metier.service.impl;

import dev.black.metier.service.BookService;
import dev.black.metier.dao.BookDAO;
import dev.black.metier.dto.*;
import dev.black.metier.entity.Book;
import dev.black.metier.exception.*;
import dev.black.metier.mapper.BookMapper;

import java.util.List;
import java.util.stream.Collectors;

public class BookServiceImpl implements BookService {
    private final BookDAO bookDAO;

    public BookServiceImpl(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    @Override
    public BookResponseDto createBook(BookCreateRequestDto request) {
        if (bookDAO.existsByIsbn(request.getIsbn())) {
            throw new DuplicateEntityException("ISBN already exists");
        }
        Book book = BookMapper.toEntity(request);
        Book saved = bookDAO.save(book);
        return BookMapper.toResponseDto(saved);
    }

    @Override
    public BookResponseDto updateBook(BookUpdateRequestDto request) {
        Book book = bookDAO.findById(request.getId())
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        BookMapper.updateEntityFromDto(request, book);
        Book updated = bookDAO.update(book);
        return BookMapper.toResponseDto(updated);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookDAO.existsById(id)) {
            throw new EntityNotFoundException("Book not found");
        }
        bookDAO.delete(id);
    }

    @Override
    public BookResponseDto getBookById(Long id) {
        Book book = bookDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        return BookMapper.toResponseDto(book);
    }

    @Override
    public BookResponseDto getBookByIsbn(String isbn) {
        Book book = bookDAO.findByIsbn(isbn)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        return BookMapper.toResponseDto(book);
    }

    @Override
    public BookSearchResponseDto findBooks(BookSearchRequestDto request) {
        List<Book> books = bookDAO.findAll(
            request.getPage(),
            request.getSize(),
            request.getSort(),
            request.getTitle(),
            request.getAuthor(),
            request.getGenre()
        );
        List<BookDto> bookDtos = books.stream().map(BookMapper::toDto).collect(Collectors.toList());
        long totalCount = books.size();
        PaginationResponseDto pagination = new PaginationResponseDto(
                request.getPage(),
                request.getSize(),
                totalCount,
                (int) Math.ceil((double) totalCount / request.getSize()));
        return new BookSearchResponseDto(bookDtos, pagination);
    }

    @Override
    public boolean isBookAvailable(String isbn) {
        return bookDAO.isBookAvailable(isbn);
    }
}
