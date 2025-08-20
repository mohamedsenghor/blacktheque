package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserSearchRequestDto extends PaginationRequestDto {

    private String firstName;
    private String lastName;
    private String email;

}
