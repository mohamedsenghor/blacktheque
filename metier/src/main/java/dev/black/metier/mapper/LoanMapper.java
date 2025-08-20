package dev.black.metier.mapper;

import dev.black.metier.dto.LoanDto;
import dev.black.metier.dto.LoanResponseDto;
import dev.black.metier.dto.LoanCreateRequestDto;
import dev.black.metier.dto.LoanReturnRequestDto;
import dev.black.metier.entity.Book;
import dev.black.metier.entity.Loan;
import dev.black.metier.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public class LoanMapper {

    private LoanMapper() {

    }

    public static LoanDto toDto(Loan entity) {
        if (entity == null) return null;
        return new LoanDto(
                entity.getId(),
                entity.getBook() != null ? entity.getBook().getId() : null,
                entity.getUser() != null ? entity.getUser().getId() : null,
                entity.getLoanDate(),
                entity.getDueDate(),
                entity.getReturnDate(),
                entity.getStatus() != null ? entity.getStatus().name() : null
        );
    }

    public static LoanResponseDto toResponseDto(Loan entity) {
        if (entity == null) return null;
        return new LoanResponseDto(
                entity.getId(),
                entity.getBook() != null ? entity.getBook().getId() : null,
                entity.getUser() != null ? entity.getUser().getId() : null,
                entity.getLoanDate(),
                entity.getDueDate(),
                entity.getReturnDate(),
                entity.getStatus() != null ? entity.getStatus().name() : null
        );
    }

    public static Loan toEntity(LoanDto dto, Book book, User user) {
        if (dto == null) return null;
        Loan loan = new Loan();
        loan.setId(dto.getId());
        loan.setBook(book);
        loan.setUser(user);
        loan.setLoanDate(dto.getLoanDate());
        loan.setDueDate(dto.getDueDate());
        loan.setReturnDate(dto.getReturnDate());
        if (dto.getStatus() != null) {
            loan.setStatus(Loan.LoanStatus.valueOf(dto.getStatus()));
        }
        return loan;
    }

    public static Loan toEntity(LoanCreateRequestDto dto, Book book, User user) {
        if (dto == null) return null;
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setUser(user);
        // loanDate et dueDate doivent être fixés dans le service métier selon la logique métier
        loan.setStatus(Loan.LoanStatus.ON_LOAN);
        return loan;
    }

    public static void updateReturnDateAndStatus(Loan entity, LoanReturnRequestDto dto) {
        if (entity == null || dto == null) return;
        entity.setReturnDate(java.time.LocalDate.now());
        entity.setStatus(Loan.LoanStatus.RETURNED);
    }

    public static List<LoanDto> toDtoList(List<Loan> entities) {
        if (entities == null) return null;
        return entities.stream()
                .map(LoanMapper::toDto)
                .collect(Collectors.toList());
    }
}