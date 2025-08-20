package dev.black.soap.webservice.service;

import dev.black.metier.dto.*;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService
public interface UserWebService {
    @WebMethod(operationName = "getUserById")
    UserResponseDto getUserById(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "getUserByEmail")
    UserResponseDto getUserByEmail(@WebParam(name = "email") String email);

    @WebMethod(operationName = "findUsers")
    UserSearchResponseDto findUsers(@WebParam(name = "request") UserSearchRequestDto request);

    @WebMethod(operationName = "createUser")
    UserResponseDto createUser(@WebParam(name = "request") UserCreateRequestDto request);

    @WebMethod(operationName = "updateUser")
    UserResponseDto updateUser(@WebParam(name = "request") UserUpdateRequestDto request);

    @WebMethod(operationName = "deleteUser")
    void deleteUser(@WebParam(name = "id") Long id);
}
