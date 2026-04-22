package com.project.TaskManagerDSA.service;

import com.project.TaskManagerDSA.model.Task;
import com.project.TaskManagerDSA.repository.TaskRepository;
import lombok.Getter;
import org.springframework.stereotype.Service;
import com.project.TaskManagerDSA.dsa.PriorityScheduler;
import com.project.TaskManagerDSA.dsa.UndoStack;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;
    @Getter
    private PriorityScheduler scheduler = new PriorityScheduler();
    private UndoStack undoStack = new UndoStack();

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }
    public List<Task> getPriorityTasks() {
        List<Task> tasks = repo.findAll();
        System.out.println("Tasks from DB: " + tasks.size()); // debug
        return scheduler.getSortedTasks(tasks);
    }

    public Task createTask(Task task) {
        Task saved = repo.save(task);
        scheduler.addTask(saved); // DSA integration
        return saved;
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public void deleteTask(Long id) {
        Task task = repo.findById(id).orElse(null);

        if (task != null) {
            undoStack.push(task);   // store before deleting
            repo.deleteById(id);
        }
    }
    public Task undoDelete() {
        if (!undoStack.isEmpty()) {
            Task task = undoStack.pop();

            task.setId(null);

            return repo.save(task);
        }
        throw new RuntimeException("No task to undo");
    }


}