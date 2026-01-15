package com.chirag.projects.softlaunch_backend.service;

import com.chirag.projects.softlaunch_backend.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
     List<PlanResponse> getAllActivePlans();
}
