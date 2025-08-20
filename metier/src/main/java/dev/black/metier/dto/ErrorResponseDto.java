package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponseDto implements Serializable {

    private String code;       // ex: "NOT_FOUND", "VALIDATION_ERROR"
    private String message;    // message lisible pour l’utilisateur
    private String details;

}
