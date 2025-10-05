package com.credilya.todo.jpa.repository;

import com.credilya.todo.jpa.entity.TodoEntity;
import com.credilya.todo.model.todo.TodoStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataTodoRepository extends JpaRepository<TodoEntity, Long> {
    Optional<TodoEntity> findByTitle(String title);
    List<TodoEntity> findByStatus(TodoStatus status);
    boolean existsByTitle(String title);
}