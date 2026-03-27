package com.tushar.networkInventoryManagement.user.controller;

import com.tushar.networkInventoryManagement.user.dto.AuthResponseDTO;
import com.tushar.networkInventoryManagement.user.dto.LoginRequestDTO;
import com.tushar.networkInventoryManagement.user.dto.UserRequestDTO;
import com.tushar.networkInventoryManagement.user.dto.UserResponseDTO;
import com.tushar.networkInventoryManagement.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO createdUser = userService.registerUser(userRequestDTO);
        return new ResponseEntity<UserResponseDTO>(createdUser, HttpStatus.CREATED);
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponseDTO> authenticateUser(@RequestBody LoginRequestDTO loginRequestDTO) {
        AuthResponseDTO authResponseDTO = userService.authenticateUser(loginRequestDTO.getUsername(), loginRequestDTO.getPassword());
        return new ResponseEntity<>(authResponseDTO, HttpStatus.ACCEPTED);
    }
}
