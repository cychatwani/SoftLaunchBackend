package com.chirag.projects.softlaunch_backend.entity;

import com.chirag.projects.softlaunch_backend.enums.ProjectRole;

import java.time.Instant;

public class ProjectMember {

    ProjectMemberId id;

    Project project;

    User user;

    ProjectRole projectRole;

    Instant invitedAt;
    Instant acceptedAt;
}
