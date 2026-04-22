package com.project.TaskManagerDSA.controller;

import com.project.TaskManagerDSA.model.Task;
import com.project.TaskManagerDSA.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins="*")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        return service.createTask(task);
    }

    @GetMapping
    public List<Task> getAll() {
        return service.getAllTasks();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteTask(id);
    }

    @GetMapping("/priority")
    public List<Task> getPriorityTasks() {
        return service.getPriorityTasks();
    }

    @PostMapping("/undo")
    public Task undoDelete() {
        return service.undoDelete();
    }

}