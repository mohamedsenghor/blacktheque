package dev.black.soap.webservice.service.impl;

import dev.black.metier.dao.impl.UserDAOImpl;
import dev.black.metier.dto.*;
import dev.black.metier.exception.DuplicateEntityException;
import dev.black.metier.exception.EntityNotFoundException;
import dev.black.metier.exception.InvalidRequestException;
import dev.black.metier.service.UserService;
import dev.black.metier.service.impl.UserServiceImpl;
import dev.black.soap.webservice.service.UserWebService;
import jakarta.jws.WebService;

@WebService(endpointInterface = "dev.black.soap.webservice.service.UserWebService")
public class UserWebServiceImpl implements UserWebService {

    private UserService userService = new UserServiceImpl(new UserDAOImpl());

    @Override
    public UserResponseDto getUserById(Long id) {
        try {
            return userService.getUserById(id);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("User not found: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        try {
            return userService.getUserByEmail(email);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("User not found: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public UserSearchResponseDto findUsers(UserSearchRequestDto request) {
        try {
            return userService.findUsers(request);
        } catch (InvalidRequestException e) {
            throw new RuntimeException("Invalid search request: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public UserResponseDto createUser(UserCreateRequestDto request) {
        try {
            return userService.createUser(request);
        } catch (DuplicateEntityException e) {
            throw new RuntimeException("Duplicate email: " + e.getMessage());
        } catch (InvalidRequestException e) {
            throw new RuntimeException("Invalid request: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public UserResponseDto updateUser(UserUpdateRequestDto request) {
        try {
            return userService.updateUser(request);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        } catch (InvalidRequestException e) {
            throw new RuntimeException("Invalid request: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }

    @Override
    public void deleteUser(Long id) {
        try {
            userService.deleteUser(id);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }
    }
}
