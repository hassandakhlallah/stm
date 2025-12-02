package com.example.stm.repository;

import com.example.stm.model.Course;
import com.example.stm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByOwner(User owner);
}
