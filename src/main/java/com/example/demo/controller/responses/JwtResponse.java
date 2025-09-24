package com.example.demo.controller.responses;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response with AccessToken and RefreshToken")
public record JwtResponse(String accessToken, String refreshToken) {}
