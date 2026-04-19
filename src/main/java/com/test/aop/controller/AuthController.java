package com.test.aop.controller;

import com.test.aop.dto.LoginRequest;
import com.test.aop.dto.LoginResponse;
import com.test.aop.service.JwtService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
            )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token);
    }

    @PostMapping("/create-user")
    @PreAuthorize("hasRole('ADMIN')")
    public String createUser(@RequestBody LoginRequest request) {
        return "User created";
    }

    @PostMapping("/update-user")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateUser(@RequestBody LoginRequest request) {
        return "User Updated";
    }

    @GetMapping("/get-user")
    @PreAuthorize("hasRole('DEV')")
    public String getUser(@RequestBody LoginRequest request) {
        return "Get User";
    }

    @DeleteMapping("/delete-user/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUser(@PathVariable Long id) {
        return "Delete user " + id;
    }
}
