package com.project.TaskManagerDSA.dsa;

import com.project.TaskManagerDSA.model.Task;

import java.util.Stack;

public class UndoStack {

    private Stack<Task> stack = new Stack<>();

    public void push(Task task) {
        stack.push(task);
    }

    public Task pop() {
        if (!stack.isEmpty()) {
            return stack.pop();
        }
        return null;
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}