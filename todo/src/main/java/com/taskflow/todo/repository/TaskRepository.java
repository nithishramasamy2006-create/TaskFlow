package com.taskflow.todo.repository;

import com.taskflow.todo.entity.Priority;
import com.taskflow.todo.entity.Status;
import com.taskflow.todo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TaskRepository extends JpaRepository<Task,Long> {
    long countByStatus(Status status);

    long countByPriority(Priority priority);


    List<Task> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String title,
            String description);

    List<Task> findByStatus(Status status);
}
