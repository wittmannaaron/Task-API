package com.example.taskmanagement.service;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createTask_ValidTask_ReturnsCreatedTask() {
        // Arrange
        Task taskToCreate = new Task("New Task", "Description", false);
        when(taskRepository.save(any(Task.class))).thenReturn(taskToCreate);

        // Act
        Task createdTask = taskService.createTask(taskToCreate);

        // Assert
        assertNotNull(createdTask);
        assertEquals("New Task", createdTask.getTitle());
        assertEquals("Description", createdTask.getDescription());
        assertFalse(createdTask.isCompleted());
        verify(taskRepository).save(taskToCreate);
    }

    @Test
    void getAllTasks_ReturnsListOfTasks() {
        // Arrange
        List<Task> expectedTasks = Arrays.asList(
            new Task("Task 1", "Description 1", false),
            new Task("Task 2", "Description 2", true)
        );
        when(taskRepository.findAll()).thenReturn(expectedTasks);

        // Act
        List<Task> actualTasks = taskService.getAllTasks();

        // Assert
        assertEquals(expectedTasks.size(), actualTasks.size());
        assertEquals(expectedTasks, actualTasks);
        verify(taskRepository).findAll();
    }

    @Test
    void getTaskById_ExistingId_ReturnsTask() {
        // Arrange
        Long taskId = 1L;
        Task expectedTask = new Task("Task 1", "Description", false);
        expectedTask.setId(taskId);
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(expectedTask));

        // Act
        Optional<Task> actualTask = taskService.getTaskById(taskId);

        // Assert
        assertTrue(actualTask.isPresent());
        assertEquals(expectedTask, actualTask.get());
        verify(taskRepository).findById(taskId);
    }

    @Test
    void getTaskById_NonExistingId_ReturnsEmptyOptional() {
        // Arrange
        Long taskId = 1L;
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act
        Optional<Task> actualTask = taskService.getTaskById(taskId);

        // Assert
        assertFalse(actualTask.isPresent());
        verify(taskRepository).findById(taskId);
    }

    @Test
    void updateTask_ExistingTask_ReturnsUpdatedTask() {
        // Arrange
        Long taskId = 1L;
        Task existingTask = new Task("Old Title", "Old Description", false);
        existingTask.setId(taskId);

        Task updatedTaskData = new Task("New Title", "New Description", true);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Task result = taskService.updateTask(taskId, updatedTaskData);

        // Assert
        assertNotNull(result);
        assertEquals(taskId, result.getId());
        assertEquals("New Title", result.getTitle());
        assertEquals("New Description", result.getDescription());
        assertTrue(result.isCompleted());

        verify(taskRepository).findById(taskId);
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void updateTask_NonExistingTask_ReturnsNull() {
        // Arrange
        Long taskId = 1L;
        Task updatedTaskData = new Task("New Title", "New Description", true);

        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act
        Task result = taskService.updateTask(taskId, updatedTaskData);

        // Assert
        assertNull(result);

        verify(taskRepository).findById(taskId);
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void deleteTask_ExistingId_DeletesTask() {
        // Arrange
        Long taskId = 1L;

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository).deleteById(taskId);
    }
}
