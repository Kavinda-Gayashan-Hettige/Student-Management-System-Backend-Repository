package edu.kavi.service;

import edu.kavi.dto.RequestDto.RegisterRequest;
import edu.kavi.dto.RequestDto.UserRequest;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {
    List<UserRequest> getAllUsers();
    UserRequest saveUser(UserRequest userDto);

    void registerUser(@Valid RegisterRequest request);

    void deleteUser(Long id);
}