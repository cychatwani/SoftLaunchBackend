package com.chirag.projects.softlaunch_backend.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
