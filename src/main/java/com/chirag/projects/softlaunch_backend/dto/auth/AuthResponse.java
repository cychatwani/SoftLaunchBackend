package com.chirag.projects.softlaunch_backend.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {

}
