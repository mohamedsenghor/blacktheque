package dev.black.metier.service;

import dev.black.metier.dto.*;

public interface UserService {
    UserResponseDto createUser(UserCreateRequestDto request);
    UserResponseDto updateUser(UserUpdateRequestDto request);
    void deleteUser(Long id);
    UserResponseDto getUserById(Long id);
    UserResponseDto getUserByEmail(String email);
    UserSearchResponseDto findUsers(UserSearchRequestDto request);
}
