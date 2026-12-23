package com.taskflow.controller;

import com.taskflow.dto.dashboard.DashboardResponse;
import com.taskflow.service.DashboardService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/statistics")
    public ResponseEntity<DashboardResponse> getStatistics(
            Authentication authentication) {

        return ResponseEntity.ok(
                dashboardService.getStatistics(authentication.getName()));
    }
}