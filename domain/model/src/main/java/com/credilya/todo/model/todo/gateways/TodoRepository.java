package com.credilya.todo.model.todo.gateways;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;

import java.util.List;
import java.util.Optional;

public interface TodoRepository {
    Todo save(Todo todo);
    Optional<Todo> findById(Long id);
    Optional<Todo> findByTitle(String title);
    List<Todo> findAll();
    List<Todo> findByStatus(TodoStatus status);
    void deleteById(Long id);
    boolean existsByTitle(String title);
}