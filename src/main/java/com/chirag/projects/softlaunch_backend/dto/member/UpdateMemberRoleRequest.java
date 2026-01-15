package com.chirag.projects.softlaunch_backend.dto.member;

import com.chirag.projects.softlaunch_backend.enums.ProjectRole;

public record UpdateMemberRoleRequest(ProjectRole role) {
}
