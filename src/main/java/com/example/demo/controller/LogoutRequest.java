package com.example.demo.controller;

public record LogoutRequest(String accessToken, String refreshToken) { }
