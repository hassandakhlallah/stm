package com.example.stm.service;

import com.example.stm.model.Task;
import com.example.stm.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TaskServiceTest {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void createTaskShouldSetDefaultStatusAndPriority() {
        Task t = new Task();
        t.setTitle("JUnit task");
        t.setDueDate(LocalDate.now().plusDays(1));

        Task saved = taskService.createTask(t);
        assertNotNull(saved.getId());
        assertEquals(Task.Status.TODO, saved.getStatus());
        assertEquals(Task.Priority.MEDIUM, saved.getPriority());
    }
}
