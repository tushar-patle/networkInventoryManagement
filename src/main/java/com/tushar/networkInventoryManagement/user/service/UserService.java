package com.tushar.networkInventoryManagement.user.service;

import com.tushar.networkInventoryManagement.user.dto.AuthResponseDTO;
import com.tushar.networkInventoryManagement.user.dto.UserRequestDTO;
import com.tushar.networkInventoryManagement.user.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO registerUser(UserRequestDTO userRequestDTO);
    AuthResponseDTO authenticateUser(String username, String password);
    UserResponseDTO getUserById(long id);
    UserResponseDTO updateUser(long id, UserRequestDTO userRequestDTO);
    void deleteUser(long id);
}
