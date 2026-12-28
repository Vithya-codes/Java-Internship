package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.Priority;
import com.example.taskmanagement.Status;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(Status status);

    List<Task> findAll(Sort sort);
    // Find Tasks By Priority
List<Task> findByPriority(Priority priority);
List<Task> findByTitleContainingIgnoreCase(String title);
List<Task> findByDueDate(LocalDate dueDate);
}