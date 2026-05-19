package com.ordonez.taskmanager.service;

import com.ordonez.taskmanager.entity.Task;
import com.ordonez.taskmanager.exception.TaskNotFoundException;
import com.ordonez.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }
    public Task save(Task task) {
        return taskRepository.save(task);
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(
                        "Task not found with id " + id
                ));
    }

    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }
}
