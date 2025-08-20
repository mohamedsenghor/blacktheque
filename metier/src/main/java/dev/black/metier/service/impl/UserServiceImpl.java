package dev.black.metier.service.impl;

import dev.black.metier.dao.UserDAO;
import dev.black.metier.dto.*;
import dev.black.metier.entity.User;
import dev.black.metier.exception.DuplicateEntityException;
import dev.black.metier.exception.EntityNotFoundException;
import dev.black.metier.exception.InvalidRequestException;
import dev.black.metier.mapper.UserMapper;
import dev.black.metier.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

public class UserServiceImpl implements UserService {
    private final UserDAO userDAO;

    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public UserResponseDto createUser(UserCreateRequestDto request) {
        if (userDAO.existsByEmail(request.getEmail())) {
            throw new DuplicateEntityException("Email already exists");
        }
        User user = UserMapper.toEntity(request);
        User saved = userDAO.save(user);
        return UserMapper.toResponseDto(saved);
    }

    @Override
    public UserResponseDto updateUser(UserUpdateRequestDto request) {
        User user = userDAO.findById(request.getId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        UserMapper.updateEntityFromDto(request, user);
        User updated = userDAO.update(user);
        return UserMapper.toResponseDto(updated);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userDAO.existsById(id)) {
            throw new EntityNotFoundException("User not found");
        }
        userDAO.delete(id);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return UserMapper.toResponseDto(user);
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        User user = userDAO.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return UserMapper.toResponseDto(user);
    }

    @Override
    public UserSearchResponseDto findUsers(UserSearchRequestDto request) {
        List<User> users = userDAO.findAll(
            request.getPage(),
            request.getSize(),
            request.getSort(),
            request.getFirstName(),
            request.getLastName(),
            request.getEmail()
        );
        List<UserDto> userDtos = users.stream().map(UserMapper::toDto).collect(Collectors.toList());
        long totalCount = users.size();
        PaginationResponseDto pagination = new PaginationResponseDto(
                request.getPage(),
                request.getSize(),
                totalCount,
                (int) Math.ceil((double) totalCount / request.getSize()));
        return new UserSearchResponseDto(userDtos, pagination);
    }
}
