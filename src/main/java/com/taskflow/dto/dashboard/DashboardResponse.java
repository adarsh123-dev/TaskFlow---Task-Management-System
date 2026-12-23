package com.taskflow.dto.dashboard;

public record DashboardResponse(

    long totalTasks,
    long pendingTasks,
    long inProgressTasks,
    long completedTasks,
    long overdueTasks

) {
}