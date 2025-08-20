package dev.black.metier.dto;

import dev.black.metier.mapper.LocalDateAdapter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanDto implements Serializable {

    private Long id;
    private Long bookId;
    private Long userId;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate loanDate;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate dueDate;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate returnDate;
    private String status; // ON_LOAN, RETURNED, OVERDUE

}
