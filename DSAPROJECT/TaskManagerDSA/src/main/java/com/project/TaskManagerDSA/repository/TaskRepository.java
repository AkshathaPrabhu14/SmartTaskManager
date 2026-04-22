package com.project.TaskManagerDSA.repository;

import com.project.TaskManagerDSA.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
