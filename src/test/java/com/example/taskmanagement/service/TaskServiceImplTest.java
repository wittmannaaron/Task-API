package com.example.taskmanagement.controller;

import com.example.taskmanagement.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testCreateAndGetTask() {
        // Create a new task
        Task newTask = new Task("Test Task", "Test Description", false);
        ResponseEntity<Task> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/api/tasks", newTask, Task.class);
        
        assertEquals(HttpStatus.OK, createResponse.getStatusCode());
        Task createdTask = createResponse.getBody();
        assertNotNull(createdTask);
        assertNotNull(createdTask.getId());
        assertEquals(newTask.getTitle(), createdTask.getTitle());
        
        // Get the created task
        ResponseEntity<Task> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/tasks/" + createdTask.getId(), Task.class);
        
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        Task retrievedTask = getResponse.getBody();
        assertNotNull(retrievedTask);
        assertEquals(createdTask.getId(), retrievedTask.getId());
        assertEquals(createdTask.getTitle(), retrievedTask.getTitle());
    }

    @Test
    void testGetAllTasks() {
        // Create a couple of tasks
        Task task1 = new Task("Task 1", "Description 1", false);
        Task task2 = new Task("Task 2", "Description 2", true);
        
        restTemplate.postForEntity("http://localhost:" + port + "/api/tasks", task1, Task.class);
        restTemplate.postForEntity("http://localhost:" + port + "/api/tasks", task2, Task.class);
        
        // Get all tasks
        ResponseEntity<List> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/tasks", List.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Task> tasks = response.getBody();
        assertNotNull(tasks);
        assertTrue(tasks.size() >= 2);
    }

    @Test
    void testUpdateTask() {
        // Create a new task
        Task newTask = new Task("Original Task", "Original Description", false);
        ResponseEntity<Task> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/api/tasks", newTask, Task.class);
        Task createdTask = createResponse.getBody();
        assertNotNull(createdTask);
        
        // Update the task
        createdTask.setTitle("Updated Task");
        createdTask.setCompleted(true);
        restTemplate.put("http://localhost:" + port + "/api/tasks/" + createdTask.getId(), createdTask);
        
        // Get the updated task
        ResponseEntity<Task> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/tasks/" + createdTask.getId(), Task.class);
        
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        Task updatedTask = getResponse.getBody();
        assertNotNull(updatedTask);
        assertEquals("Updated Task", updatedTask.getTitle());
        assertTrue(updatedTask.isCompleted());
    }

    @Test
    void testDeleteTask() {
        // Create a new task
        Task newTask = new Task("Task to Delete", "This task will be deleted", false);
        ResponseEntity<Task> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/api/tasks", newTask, Task.class);
        Task createdTask = createResponse.getBody();
        assertNotNull(createdTask);
        
        // Delete the task
        restTemplate.delete("http://localhost:" + port + "/api/tasks/" + createdTask.getId());
        
        // Try to get the deleted task
        ResponseEntity<Task> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/tasks/" + createdTask.getId(), Task.class);
        
        assertEquals(HttpStatus.NOT_FOUND, getResponse.getStatusCode());
    }
}
