package com.barath.spendy.controller;

import com.barath.spendy.dto.AuthRequestDTO;
import com.barath.spendy.dto.AuthResponseDTO;
import com.barath.spendy.dto.UserResponseDTO;
import com.barath.spendy.security.JwtUtil;
import com.barath.spendy.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody AuthRequestDTO authRequest) {
        UserResponseDTO user = userService.createUser(
            authRequest.getUsername(), 
            authRequest.getEmail(), 
            authRequest.getPassword()
        );
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO authRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                authRequest.getUsername(), 
                authRequest.getPassword()
            )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtUtil.generateToken(userDetails);

        AuthResponseDTO response = new AuthResponseDTO();
        response.setToken(jwt);
        response.setType("Bearer");
        response.setUsername(userDetails.getUsername());

        return ResponseEntity.ok(response);
    }
}
