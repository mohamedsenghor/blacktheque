package dev.black.soap.webservice.service.impl;

import dev.black.metier.dao.impl.BookDAOImpl;
import dev.black.metier.dao.impl.LoanDAOImpl;
import dev.black.metier.dao.impl.UserDAOImpl;
import dev.black.metier.dto.*;
import dev.black.metier.exception.BookNotAvailableException;
import dev.black.metier.exception.EntityNotFoundException;
import dev.black.metier.exception.LoanAlreadyReturnedException;
import dev.black.metier.service.LoanService;
import dev.black.metier.service.impl.LoanServiceImpl;
import dev.black.soap.webservice.service.LoanWebService;
import jakarta.jws.WebService;

@WebService(endpointInterface = "dev.black.soap.webservice.service.LoanWebService")
public class LoanWebServiceImpl implements LoanWebService {

    private LoanService loanService = new LoanServiceImpl(new LoanDAOImpl(), new BookDAOImpl(), new UserDAOImpl());

    @Override
    public LoanResponseDto borrowBook(LoanCreateRequestDto request) {
        try {
            return loanService.borrowBook(request);
        } catch (BookNotAvailableException e) {
            throw new RuntimeException("Book not available: " + e.getMessage());
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("Entity not found: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public LoanResponseDto returnBook(LoanReturnRequestDto request) {
        try {
            return loanService.returnBook(request);
        } catch (LoanAlreadyReturnedException e) {
            throw new RuntimeException("Loan already returned: " + e.getMessage());
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("Entity not found: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public void deleteLoan(Long id) {
        try {
            loanService.deleteLoan(id);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public LoanResponseDto getLoanById(Long id) {
        try {
            return loanService.getLoanById(id);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public LoanSearchResponseDto findLoans(LoanSearchRequestDto request) {
        try {
            return loanService.findLoans(request);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }
}
