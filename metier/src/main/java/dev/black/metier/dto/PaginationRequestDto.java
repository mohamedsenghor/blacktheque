package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginationRequestDto implements Serializable {

    private int page = 0;   // Numéro de page (0-based)
    private int size = 10;  // Taille de la page
    private String sort;    // Exemple: "title,asc" ou "author,desc"
}
