package com.example.scenicshare.controller;

import com.example.scenicshare.model.AppUser;
import com.example.scenicshare.model.SimLoginRequest;
import com.example.scenicshare.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/sim-login")
    public AppUser simLogin(@Valid @RequestBody SimLoginRequest request) {
        return authService.simLogin(request);
    }
}
