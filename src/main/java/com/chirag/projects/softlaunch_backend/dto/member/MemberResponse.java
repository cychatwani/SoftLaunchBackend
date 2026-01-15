package com.chirag.projects.softlaunch_backend.dto.member;

import com.chirag.projects.softlaunch_backend.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAt
) {
}
