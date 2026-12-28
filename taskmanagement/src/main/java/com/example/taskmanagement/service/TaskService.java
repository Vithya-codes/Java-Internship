
package com.example.taskmanagement.service;
import com.example.taskmanagement.exception.TaskNotFoundException;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.taskmanagement.Priority;
import com.example.taskmanagement.Status;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create Task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // Get All Tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get Task By ID
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(
                        "Task not found with ID: " + id
                ));
    }

    // Update Task
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = getTaskById(id);

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setStatus(updatedTask.getStatus());
        existingTask.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(existingTask);
    }

    // Delete Task
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    // Get Tasks By Status
    public List<Task> getTasksByStatus(Status status) {
        return taskRepository.findByStatus(status);
    }

    // Get Tasks Sorted By Due Date (Ascending)
    public List<Task> getTasksSortedByDueDate() {
        return taskRepository.findAll(
                Sort.by(Sort.Direction.ASC, "dueDate")
        );
    }

    // Get Tasks Sorted By Due Date (Descending)
    public List<Task> getTasksSortedByDueDateDescending() {
        return taskRepository.findAll(
                Sort.by(Sort.Direction.DESC, "dueDate")
        );
    }

    // Get Tasks By Priority
    public List<Task> getTasksByPriority(Priority priority) {
        return taskRepository.findByPriority(priority);
    }

    // Search Tasks By Title
    public List<Task> searchTasksByTitle(String title) {
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }

    // Get Tasks With Pagination
    public Page<Task> getTasksWithPagination(int page, int size) {
        return taskRepository.findAll(
                PageRequest.of(page, size)
        );
    }

    // Get Tasks By Due Date
    public List<Task> getTasksByDueDate(LocalDate dueDate) {
        return taskRepository.findByDueDate(dueDate);
    }
}
