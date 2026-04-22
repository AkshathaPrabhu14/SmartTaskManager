package com.project.TaskManagerDSA.dsa;

import com.project.TaskManagerDSA.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class PriorityScheduler {

    private PriorityQueue<Task> queue;

    public PriorityScheduler() {
        queue = new PriorityQueue<>(
                (a, b) -> Integer.compare(getPriorityValue(b), getPriorityValue(a))
        );
    }

    private int getPriorityValue(Task task) {
        switch (task.getPriority()) {
            case "HIGH": return 3;
            case "MEDIUM": return 2;
            case "LOW": return 1;
            default: return 0;
        }
    }

    public void addTask(Task task) {
        queue.add(task);
    }

    public Task getNextTask() {
        return queue.poll();
    }

    public PriorityQueue<Task> getAllTasks() {
        return queue;
    }

    public List<Task> getSortedTasks(List<Task> tasks) {
        PriorityQueue<Task> temp = new PriorityQueue<>(
                (a, b) -> Integer.compare(getPriorityValue(b), getPriorityValue(a))
        );

        temp.addAll(tasks);

        List<Task> result = new ArrayList<>();

        while (!temp.isEmpty()) {
            result.add(temp.poll());
        }

        return result;
    }
}