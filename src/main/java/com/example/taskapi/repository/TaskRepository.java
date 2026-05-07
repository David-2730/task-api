package com.example.taskapi.repository;

import com.example.taskapi.model.Task;
import com.example.taskapi.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// JpaRepository gives you: findAll, findById, save, deleteById — for free!
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Bonus: filter by status (Spring generates the SQL automatically)
    List<Task> findByStatus(TaskStatus status);
}
