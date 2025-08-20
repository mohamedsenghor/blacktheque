package dev.black.metier.dao;

import dev.black.metier.entity.Loan;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanDAO {
    Optional<Loan> findById(Long id);
    List<Loan> findAll(int page, int size, String sort, Long bookId, Long userId, String status, LocalDate loanDateFrom, LocalDate loanDateTo, LocalDate dueDateFrom, LocalDate dueDateTo);
    Loan save(Loan loan);
    Loan update(Loan loan);
    void delete(Long id);
    boolean existsActiveLoanForBook(Long bookId);
    boolean existsActiveLoanForUser(Long userId);

    boolean existsById(Long id);
}
