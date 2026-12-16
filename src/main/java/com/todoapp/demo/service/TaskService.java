package com.todoapp.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.todoapp.demo.dto.TaskRequest;
import com.todoapp.demo.dto.TaskResponse;
import com.todoapp.demo.exception.TaskNotFoundException;
import com.todoapp.demo.model.Task;
import com.todoapp.demo.repository.TaskRepository;

@Service
@Transactional
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findAll(Boolean completed) {
        List<Task> tasks = completed == null
                ? repository.findAllByOrderByCreatedAtDesc()
                : repository.findByCompletedOrderByCreatedAtDesc(completed);
        return tasks.stream().map(TaskResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return TaskResponse.from(get(id));
    }

    public TaskResponse create(TaskRequest request) {
        Task task = new Task(request.title().trim(), request.description());
        task.setCompleted(Boolean.TRUE.equals(request.completed()));
        return TaskResponse.from(repository.save(task));
    }

    public TaskResponse update(Long id, TaskRequest request) {
        Task task = get(id);
        task.setTitle(request.title().trim());
        task.setDescription(request.description());
        if (request.completed() != null) {
            task.setCompleted(request.completed());
        }
        return TaskResponse.from(task);
    }

    public TaskResponse complete(Long id) {
        Task task = get(id);
        task.setCompleted(true);
        return TaskResponse.from(task);
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Task get(Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
