package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class BookSearchRequestDto extends PaginationRequestDto {

    private String title;
    private String author;
    private String genre;

}
