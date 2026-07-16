package com.taskflow.todo.entity;

import java.util.List;

public interface TaskService {

    Task saveTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Task task);

    void deleteTask(Long id);

    long getCompletedCount();

    long getPendingCount();

    long getHighPriorityCount();

    List<Task> searchTasks(String keyword);

    List<Task> getTasksByStatus(Status status);

    long getTotalTasks();
}
