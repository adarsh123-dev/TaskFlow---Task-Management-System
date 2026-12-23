package com.taskflow.service;

import com.taskflow.dto.dashboard.DashboardResponse;
import com.taskflow.entity.TaskStatus;
import com.taskflow.entity.User;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public DashboardService(
            TaskRepository taskRepository,
            UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public DashboardResponse getStatistics(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NoSuchElementException("User not found"));

        Long userId = user.getId();

        long total = taskRepository.countByUserId(userId);

        long pending = taskRepository.countByUserIdAndStatus(
                userId, TaskStatus.TODO);

        long inProgress = taskRepository.countByUserIdAndStatus(
                userId, TaskStatus.IN_PROGRESS);

        long completed = taskRepository.countByUserIdAndStatus(
                userId, TaskStatus.COMPLETED);

        long overdue = taskRepository
                .countByUserIdAndDueDateBeforeAndStatusNot(
                        userId, LocalDate.now(), TaskStatus.COMPLETED);

        return new DashboardResponse(
                total,
                pending,
                inProgress,
                completed,
                overdue
        );
    }
}