package com.BucksTracker.backend.controller;


import com.BucksTracker.backend.dto.RegisterRequestDTO;
import com.BucksTracker.backend.dto.RegisterResponseDTO;
import com.BucksTracker.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class AuthController {


private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> registerUser(@RequestBody @Valid RegisterRequestDTO  registerRequestDTO) {
        RegisterResponseDTO registerResponseDTO = authService.registerUser(registerRequestDTO);

        return new ResponseEntity<>(registerResponseDTO, HttpStatus.CREATED);

    }








    
}
