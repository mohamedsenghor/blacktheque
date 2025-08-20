package dev.black.metier.dto;

import dev.black.metier.mapper.LocalDateAdapter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.io.Serializable;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoanSearchRequestDto extends PaginationRequestDto {

    private Long bookId;
    private Long userId;
    private String status; // ON_LOAN, RETURNED, OVERDUE
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate loanDateFrom;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate loanDateTo;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate dueDateFrom;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate dueDateTo;

}
