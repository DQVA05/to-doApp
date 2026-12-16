package com.todoapp.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todoapp.demo.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCompletedOrderByCreatedAtDesc(boolean completed);

    List<Task> findAllByOrderByCreatedAtDesc();
}
