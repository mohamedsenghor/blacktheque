package dev.black.metier.service;

import dev.black.metier.dto.*;

public interface LoanService {
    LoanResponseDto borrowBook(LoanCreateRequestDto request);
    LoanResponseDto returnBook(LoanReturnRequestDto request);
    void deleteLoan(Long id);
    LoanResponseDto getLoanById(Long id);
    LoanSearchResponseDto findLoans(LoanSearchRequestDto request);
}
