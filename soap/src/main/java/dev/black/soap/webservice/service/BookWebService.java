package dev.black.soap.webservice.service;

import dev.black.metier.dto.*;
import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;

@WebService
public interface BookWebService {
    @WebMethod(operationName = "getBookById")
    BookResponseDto getBookById(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "getBookByIsbn")
    BookResponseDto getBookByIsbn(@WebParam(name = "isbn") String isbn);

    @WebMethod(operationName = "findBooks")
    BookSearchResponseDto findBooks(@WebParam(name = "request") BookSearchRequestDto request);

    @WebMethod(operationName = "createBook")
    BookResponseDto createBook(@WebParam(name = "request") BookCreateRequestDto request);

    @WebMethod(operationName = "updateBook")
    BookResponseDto updateBook(@WebParam(name = "request") BookUpdateRequestDto request);

    @WebMethod(operationName = "deleteBook")
    void deleteBook(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "isBookAvailable")
    boolean isBookAvailable(@WebParam(name = "isbn") String isbn);
}
