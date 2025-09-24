package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/protected")
public class ProtectedController {

    @Operation(summary = "Protected endpoint", description = "Endpoint used to test JWT authentication", security = {@SecurityRequirement(name = "AuthBearer")})
    @GetMapping("/hello")
    public String hello(Authentication authentication) {
        return "Hola " + authentication.getName() + ", tienes acceso a este recurso protegido!";
    }
}