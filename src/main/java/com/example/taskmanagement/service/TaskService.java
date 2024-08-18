package com.example.taskmanagement.service;

import com.example.taskmanagement.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Optional<Task> getTaskById(Long id);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);
}
