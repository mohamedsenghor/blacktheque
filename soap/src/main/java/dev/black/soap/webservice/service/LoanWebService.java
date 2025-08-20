package dev.black.soap.webservice.service;

import dev.black.metier.dto.*;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService
public interface LoanWebService {
    @WebMethod(operationName = "borrowBook")
    LoanResponseDto borrowBook(@WebParam(name = "request") LoanCreateRequestDto request);

    @WebMethod(operationName = "returnBook")
    LoanResponseDto returnBook(@WebParam(name = "request") LoanReturnRequestDto request);

    @WebMethod(operationName = "deleteLoan")
    void deleteLoan(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "getLoanById")
    LoanResponseDto getLoanById(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "findLoans")
    LoanSearchResponseDto findLoans(@WebParam(name = "request") LoanSearchRequestDto request);
}
