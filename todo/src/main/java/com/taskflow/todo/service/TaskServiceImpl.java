package com.taskflow.todo.service;

import com.taskflow.todo.entity.Priority;
import com.taskflow.todo.entity.Status;
import com.taskflow.todo.entity.Task;
import com.taskflow.todo.entity.TaskService;
import com.taskflow.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository){
        this.repository=repository;
    }

    @Override
    public Task saveTask(Task task) {
        return repository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException(("Task not found")));
    }

    @Override
    public Task updateTask(Task task) {
        return repository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    @Override
    public long getCompletedCount() {
        return repository.countByStatus(Status.COMPLETED);
    }

    @Override
    public long getPendingCount() {
        return repository.countByStatus(Status.PENDING);
    }

    @Override
    public long getHighPriorityCount() {
        return repository.countByPriority(Priority.HIGH);
    }

    @Override
    public List<Task> searchTasks(String keyword) {

        return repository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        keyword,
                        keyword
                );
    }

    @Override
    public List<Task> getTasksByStatus(Status status) {
        return repository.findByStatus(status);
    }

    @Override
    public long getTotalTasks() {
        return repository.count();
    }

}
