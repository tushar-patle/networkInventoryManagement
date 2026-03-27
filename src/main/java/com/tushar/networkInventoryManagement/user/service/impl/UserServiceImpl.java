package com.tushar.networkInventoryManagement.user.service.impl;

import com.tushar.networkInventoryManagement.config.jwtUtil.JwtUtils;
import com.tushar.networkInventoryManagement.exception.UserAlreadyExistsException;
import com.tushar.networkInventoryManagement.exception.UserNotFoundException;
import com.tushar.networkInventoryManagement.user.dto.AuthResponseDTO;
import com.tushar.networkInventoryManagement.user.dto.UserRequestDTO;
import com.tushar.networkInventoryManagement.user.dto.UserResponseDTO;
import com.tushar.networkInventoryManagement.user.entity.Role;
import com.tushar.networkInventoryManagement.user.entity.User;
import com.tushar.networkInventoryManagement.user.repository.UserRepository;
import com.tushar.networkInventoryManagement.user.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, ModelMapper modelMapper, AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.modelMapper = modelMapper;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {
        if (userRepository.findByUsername(userRequestDTO.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("Username already exists");
        }
        if(userRepository.findByEmail(userRequestDTO.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setUsername(userRequestDTO.getUsername());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        user.setRole(Role.USER); // Default role

        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    @Override
    public AuthResponseDTO authenticateUser(String username, String password) {
        /*It is manual, we are going with framework structure
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new UserNotFoundException("Invalid credentials");
        } */
        // In a real application, you would generate a JWT or session token here

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));

        String userJwtToken = jwtUtils.generateTokenFromUsername(username, user.getRole());

        SecurityContextHolder.getContext().setAuthentication(authenticate);
        return new AuthResponseDTO(userJwtToken);
    }

    @Override
    public UserResponseDTO getUserById(long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        return modelMapper.map(user, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO updateUser(long id, UserRequestDTO userRequestDTO) {
        userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        // For simplicity, we are not updating the password or role here
        User user = new User();
        user.setUsername(userRequestDTO.getUsername());
        user.setEmail(userRequestDTO.getEmail());
        User updatedUser = userRepository.save(user);
        return modelMapper.map(updatedUser, UserResponseDTO.class);
    }

    @Override
    public void deleteUser(long id) {
        userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        userRepository.deleteById(id);
    }


}