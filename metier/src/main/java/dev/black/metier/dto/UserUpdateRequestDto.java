package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRequestDto implements Serializable {

    private Long id; // identifiant obligatoire pour savoir quel user modifier
    private String firstName;
    private String lastName;
    private String email;

}
