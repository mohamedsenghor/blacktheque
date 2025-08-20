package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanCreateRequestDto implements Serializable {

    private Long userId;
    private String isbn; // pour identifier le livre à emprunter

}
