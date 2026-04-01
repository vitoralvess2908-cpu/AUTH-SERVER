package com.example.auth.server.controller;

import com.example.auth.server.dto.AuthResponse;
import com.example.auth.server.dto.LoginRequest;
import com.example.auth.server.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticateController {
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/authenticate")
    public AuthResponse authenticate(@RequestBody LoginRequest request){
        return authenticationService.authenticate(request);
    }

    

}
