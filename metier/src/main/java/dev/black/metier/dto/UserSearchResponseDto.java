package dev.black.metier.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSearchResponseDto implements Serializable {

    private List<UserDto> users;
    private PaginationResponseDto pagination;

}
