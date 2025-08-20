package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginationResponseDto implements Serializable {

    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
}
