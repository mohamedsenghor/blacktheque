package dev.black.metier.service.impl;

import dev.black.metier.dao.BookDAO;
import dev.black.metier.dao.LoanDAO;
import dev.black.metier.dao.UserDAO;
import dev.black.metier.dto.*;
import dev.black.metier.entity.Book;
import dev.black.metier.entity.Loan;
import dev.black.metier.entity.User;
import dev.black.metier.exception.BookNotAvailableException;
import dev.black.metier.exception.EntityNotFoundException;
import dev.black.metier.exception.LoanAlreadyReturnedException;
import dev.black.metier.mapper.LoanMapper;
import dev.black.metier.service.LoanService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class LoanServiceImpl implements LoanService {
    private final LoanDAO loanDAO;
    private final BookDAO bookDAO;
    private final UserDAO userDAO;

    public LoanServiceImpl(LoanDAO loanDAO, BookDAO bookDAO, UserDAO userDAO) {
        this.loanDAO = loanDAO;
        this.bookDAO = bookDAO;
        this.userDAO = userDAO;
    }

    @Override
    public LoanResponseDto borrowBook(LoanCreateRequestDto request) {
        Book book = bookDAO.findByIsbn(request.getIsbn())
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        if (!bookDAO.isBookAvailable(request.getIsbn())) {
            throw new BookNotAvailableException("Book is not available for loan");
        }
        User user = userDAO.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Loan loan = LoanMapper.toEntity(request, book, user);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusWeeks(3));
        loan.setStatus(Loan.LoanStatus.ON_LOAN);
        Loan saved = loanDAO.save(loan);
        return LoanMapper.toResponseDto(saved);
    }

    @Override
    public LoanResponseDto returnBook(LoanReturnRequestDto request) {
        Loan loan = loanDAO.findById(request.getLoanId())
                .orElseThrow(() -> new EntityNotFoundException("Loan not found"));
        if (loan.getReturnDate() != null) {
            throw new LoanAlreadyReturnedException("Loan already returned");
        }
        loan.setReturnDate(LocalDate.now());
        loan.setStatus(Loan.LoanStatus.RETURNED);
        Loan updated = loanDAO.save(loan);
        return LoanMapper.toResponseDto(updated);
    }

    @Override
    public void deleteLoan(Long id) {
        if (!loanDAO.existsById(id)) {
            throw new EntityNotFoundException("Loan not found");
        }
        loanDAO.delete(id);
    }

    @Override
    public LoanResponseDto getLoanById(Long id) {
        Loan loan = loanDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found"));
        return LoanMapper.toResponseDto(loan);
    }

    @Override
    public LoanSearchResponseDto findLoans(LoanSearchRequestDto request) {
        List<Loan> loans = loanDAO.findAll(
            request.getPage(),
            request.getSize(),
            request.getSort(),
            request.getBookId(),
            request.getUserId(),
            request.getStatus(),
            request.getLoanDateFrom(),
            request.getLoanDateTo(),
            request.getDueDateFrom(),
            request.getDueDateTo()
        );
        List<LoanDto> loanDtos = loans.stream().map(LoanMapper::toDto).collect(Collectors.toList());
        long totalCount = loans.size();
        PaginationResponseDto pagination = new PaginationResponseDto(
                request.getPage(),
                request.getSize(),
                totalCount,
                (int) Math.ceil((double) totalCount / request.getSize()));
        return new LoanSearchResponseDto(loanDtos, pagination);
    }
}
