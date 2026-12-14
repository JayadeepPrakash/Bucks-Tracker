package com.BucksTracker.backend.service;

import com.BucksTracker.backend.dto.RegisterRequestDTO;
import com.BucksTracker.backend.dto.RegisterResponseDTO;
import com.BucksTracker.backend.exception.EmailAlreadyExistsException;
import com.BucksTracker.backend.model.Users;
import com.BucksTracker.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public RegisterResponseDTO registerUser(RegisterRequestDTO registerRequestDTO)  {


        if(userRepository.existsByEmail(registerRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

                Users savedUser = userRepository.save(new Users(registerRequestDTO.getFullName(),
                        registerRequestDTO.getEmail(),
                        passwordEncoder.encode(registerRequestDTO.getPassword())));

                RegisterResponseDTO registerResponseDTO = new RegisterResponseDTO(savedUser.getId(),
                        savedUser.getName(),
                        savedUser.getEmail(),
                        savedUser.getCreatedAt());

                return registerResponseDTO;





    }

}
