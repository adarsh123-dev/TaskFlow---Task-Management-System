package com.taskflow.repository;

import com.taskflow.entity.Task;
import com.taskflow.entity.TaskStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserId(Long userId);

    Optional<Task> findByIdAndUserId(Long id, Long userId);

    List<Task> findByUserIdAndStatus(
            Long userId, TaskStatus status);

    List<Task> findByUserIdAndTitleContainingIgnoreCase(
            Long userId, String title);

    long countByUserId(Long userId);

    long countByUserIdAndStatus(
            Long userId, TaskStatus status);

    long countByUserIdAndDueDateBeforeAndStatusNot(
            Long userId, LocalDate date, TaskStatus status);
}