package dev.black.metier.mapper;

import dev.black.metier.dto.*;
import dev.black.metier.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    private UserMapper() {
    }

    public static UserDto toDto(User entity) {
        if (entity == null) return null;
        return new UserDto(
            entity.getId(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail()
        );
    }

    public static UserResponseDto toResponseDto(User entity) {
        if (entity == null) return null;
        return new UserResponseDto(
            entity.getId(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail()
        );
    }

    public static User toEntity(UserDto dto) {
        if (dto == null) return null;
        User user = new User();
        user.setId(dto.getId());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        return user;
    }

    public static User toEntity(UserCreateRequestDto dto) {
        if (dto == null) return null;
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        return user;
    }

    public static void updateEntityFromDto(UserUpdateRequestDto dto, User entity) {
        if (dto == null || entity == null) return;
        // id non modifiable
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
    }
    
    public static List<UserDto> toDtoList(List<User> entities) {
        if (entities == null) return null;
        return entities.stream()
                       .map(UserMapper::toDto)
                       .collect(Collectors.toList());
    }

    public static List<User> toEntityList(List<UserDto> dtos) {
        if (dtos == null) return null;
        return dtos.stream()
                   .map(UserMapper::toEntity)
                   .collect(Collectors.toList());
    }
}
