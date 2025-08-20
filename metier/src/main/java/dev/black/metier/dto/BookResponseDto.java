package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDto implements Serializable {

    private Long id;
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private Integer publicationYear;
    private BigDecimal price;

}
