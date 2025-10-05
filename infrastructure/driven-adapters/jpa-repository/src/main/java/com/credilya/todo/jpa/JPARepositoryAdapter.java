package com.credilya.todo.jpa;

import com.credilya.todo.jpa.entity.TodoEntity;
import com.credilya.todo.jpa.mapper.TodoEntityMapper;
import com.credilya.todo.jpa.repository.SpringDataTodoRepository;
import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JPARepositoryAdapter implements TodoRepository {

    private final SpringDataTodoRepository repository;
    private final TodoEntityMapper mapper;

    @Override
    public Todo save(Todo todo) {
        TodoEntity entity = mapper.toEntity(todo);
        TodoEntity saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Todo> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Todo> findByTitle(String title) {
        return repository.findByTitle(title).map(mapper::toDomain);
    }

    @Override
    public List<Todo> findAll() {
        return mapper.toDomainList(repository.findAll());
    }

    @Override
    public List<Todo> findByStatus(TodoStatus status) {
        return mapper.toDomainList(repository.findByStatus(status));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsByTitle(String title) {
        return repository.existsByTitle(title);
    }
}