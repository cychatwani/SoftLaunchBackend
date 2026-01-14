package com.chirag.projects.softlaunch_backend.entity;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Plan {
    Long id;

    String name;

    String stripePriceId;
    Integer maxProjects;
    Integer maxTokensPerDay;
    Integer maxPreviews;// maximum number of previews allowed in that plan
    Boolean unlimitedAi; // unlimited access to LLM, ignore maxtokens per day if true

    Boolean active;

}
