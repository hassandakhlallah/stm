package com.example.stm.config;

import com.example.stm.model.Course;
import com.example.stm.model.Task;
import com.example.stm.model.User;
import com.example.stm.repository.CourseRepository;
import com.example.stm.repository.TaskRepository;
import com.example.stm.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final TaskRepository taskRepository;

    public DataInitializer(UserRepository userRepository,
                           CourseRepository courseRepository,
                           TaskRepository taskRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        // Dev: on nettoie tout et on recrée les données de démo
        taskRepository.deleteAll();
        courseRepository.deleteAll();
        userRepository.deleteAll();

        User user = new User("student@example.com", "password", "Test Student");
        userRepository.save(user);

        Course seCourse = new Course("Software Engineering", "02GLOES5", user);
        courseRepository.save(seCourse);

        Task t1 = new Task(
                "Finish SRS document",
                "Complete the STM SRS and send it to the instructor.",
                seCourse,
                LocalDate.now().plusDays(3)
        );
        t1.setPriority(Task.Priority.HIGH);
        t1.setAssignedTo("Test Student");
        t1.setStoryPoints(5);       // <--- nouveau
        t1.setSprintNumber(1);


        Task t2 = new Task(
                "Implement TaskController",
                "Create Spring Boot REST controller for tasks.",
                seCourse,
                LocalDate.now().plusDays(7)
        );
        t2.setPriority(Task.Priority.MEDIUM);
        t2.setAssignedTo("Alex");
        t2.setStoryPoints(3);       // <--- nouveau
        t2.setSprintNumber(1);      // <--- nouveau


        taskRepository.saveAll(List.of(t1, t2));
    }
}
