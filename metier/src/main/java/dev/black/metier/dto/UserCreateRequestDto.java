package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateRequestDto implements Serializable {

    private String firstName;
    private String lastName;
    private String email;

}
