package com.chirag.projects.softlaunch_backend.entity;

import com.chirag.projects.softlaunch_backend.enums.SubscriptionStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Subscription {
    Long id;

    User user;

    Plan plan;

    String stripeCustomerId;
    String stripeSubscriptionID;
    SubscriptionStatus status;


    Instant currentPeriodStart;
    Instant currentPeriodEnd;
    Boolean cancelPeriodEnd = false;

    Instant createdAt;
    Instant updatedAt;
}
