package com.chirag.projects.softlaunch_backend.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/* TODO
*  1) Make Login Type for the google login jwt for now lets finish with the password login
*  */

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    Long id;


    String email;
    String passwordHash;


    String givenName;
    String surName;
    String fullName;


    String avatarUrl;

    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt;

}
