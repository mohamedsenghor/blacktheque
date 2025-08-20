package dev.black.metier.service;

import dev.black.metier.dto.BookCreateRequestDto;
import dev.black.metier.dto.BookResponseDto;
import dev.black.metier.dto.BookSearchRequestDto;
import dev.black.metier.dto.BookSearchResponseDto;
import dev.black.metier.dto.BookUpdateRequestDto;

public interface BookService {
    BookResponseDto createBook(BookCreateRequestDto request);
    BookResponseDto updateBook(BookUpdateRequestDto request);
    void deleteBook(Long id);
    BookResponseDto getBookById(Long id);
    BookResponseDto getBookByIsbn(String isbn);
    BookSearchResponseDto findBooks(BookSearchRequestDto request);
    boolean isBookAvailable(String isbn);
}
