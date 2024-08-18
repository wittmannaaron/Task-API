package com.example.taskmanagement.service;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task createTask(Task task) {
        // TODO: Implement create task logic
        return null;
    }

    @Override
    public List<Task> getAllTasks() {
        // TODO: Implement get all tasks logic
        return null;
    }

    @Override
    public Optional<Task> getTaskById(Long id) {
        // TODO: Implement get task by id logic
        return Optional.empty();
    }

    @Override
    public Task updateTask(Long id, Task task) {
        // TODO: Implement update task logic
        return null;
    }

    @Override
    public void deleteTask(Long id) {
        // TODO: Implement delete task logic
    }
}
