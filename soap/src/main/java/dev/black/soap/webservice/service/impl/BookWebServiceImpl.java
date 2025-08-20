package dev.black.soap.webservice.service.impl;

import dev.black.metier.dao.impl.BookDAOImpl;
import dev.black.metier.dto.*;
import dev.black.metier.exception.DuplicateEntityException;
import dev.black.metier.exception.EntityNotFoundException;
import dev.black.metier.exception.InvalidRequestException;
import dev.black.metier.service.BookService;
import dev.black.metier.service.impl.BookServiceImpl;
import dev.black.soap.webservice.service.BookWebService;
import jakarta.jws.WebService;

@WebService(endpointInterface = "dev.black.soap.webservice.service.BookWebService")
public class BookWebServiceImpl implements BookWebService {

    private final BookService bookService = new BookServiceImpl(new BookDAOImpl());

    @Override
    public BookResponseDto getBookById(Long id) {
        try {
            return bookService.getBookById(id);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public BookResponseDto getBookByIsbn(String isbn) {
        try {
            return bookService.getBookByIsbn(isbn);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public BookSearchResponseDto findBooks(BookSearchRequestDto request) {
        try {
            return bookService.findBooks(request);
        } catch (InvalidRequestException e) {
            throw new RuntimeException("Invalid search request: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public BookResponseDto createBook(BookCreateRequestDto request) {
        try {
            return bookService.createBook(request);
        } catch (DuplicateEntityException e) {
            throw new RuntimeException("Duplicate ISBN: " + e.getMessage());
        } catch (InvalidRequestException e) {
            throw new RuntimeException("Invalid request: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public BookResponseDto updateBook(BookUpdateRequestDto request) {
        try {
            return bookService.updateBook(request);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("Book not found: " + e.getMessage());
        } catch (InvalidRequestException e) {
            throw new RuntimeException("Invalid request: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public void deleteBook(Long id) {
        try {
            bookService.deleteBook(id);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("Book not found: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public boolean isBookAvailable(String isbn) {
        try {
            return bookService.isBookAvailable(isbn);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("Book not found: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }
}
