package com.taskflow.dto.task;

import com.taskflow.entity.Priority;
import com.taskflow.entity.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskResponse(

    Long id,
    String title,
    String description,
    Priority priority,
    TaskStatus status,
    LocalDate dueDate,
    LocalDateTime createdAt

) {
}