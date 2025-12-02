package com.example.stm.repository;

import com.example.stm.model.Task;
import com.example.stm.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCourse(Course course);

    List<Task> findByDueDateBetween(LocalDate start, LocalDate end);

    List<Task> findByStatus(Task.Status status);
}

