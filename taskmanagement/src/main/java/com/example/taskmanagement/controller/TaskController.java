
package com.example.taskmanagement.controller;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.service.TaskService;
import com.example.taskmanagement.Priority;
import com.example.taskmanagement.Status;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create Task
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task) {
        return taskService.createTask(task);
    }

    // Get All Tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // Get Task By ID
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    // Update Task
    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {

        return taskService.updateTask(id, task);
    }

    // Delete Task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }

    // Get Tasks By Status
    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable Status status) {
        return taskService.getTasksByStatus(status);
    }

    // Get Tasks Sorted By Due Date (Ascending)
    @GetMapping("/sort/due-date")
    public List<Task> getTasksSortedByDueDate() {
        return taskService.getTasksSortedByDueDate();
    }

    // Get Tasks Sorted By Due Date (Descending)
    @GetMapping("/sort/due-date/desc")
    public List<Task> getTasksSortedByDueDateDescending() {
        return taskService.getTasksSortedByDueDateDescending();
    }

    // Get Tasks By Priority
    @GetMapping("/priority/{priority}")
    public List<Task> getTasksByPriority(@PathVariable Priority priority) {
        return taskService.getTasksByPriority(priority);
    }

    // Search Tasks By Title
    @GetMapping("/search")
    public List<Task> searchTasksByTitle(@RequestParam String title) {
        return taskService.searchTasksByTitle(title);
    }

    // Get Tasks With Pagination
    @GetMapping("/page")
    public Page<Task> getTasksWithPagination(
            @RequestParam int page,
            @RequestParam int size) {

        return taskService.getTasksWithPagination(page, size);
    }

    // Get Tasks By Due Date
    @GetMapping("/date/{dueDate}")
    public List<Task> getTasksByDueDate(@PathVariable LocalDate dueDate) {
        return taskService.getTasksByDueDate(dueDate);
    }
}
