package com.credilya.todo.usecase.createtodo;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.commands.CreateTodoCommand;
import com.credilya.todo.model.todo.exceptions.TodoAlreadyExistsException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class CreateTodoUseCase {
    private final TodoRepository todoRepository;

    public Todo execute(CreateTodoCommand command) {
        // Validar si ya existe
        if (todoRepository.existsByTitle(command.getTitle())) {
            throw new TodoAlreadyExistsException(command.getTitle());
        }

        // Crear el todo
        Todo todo = Todo.builder()
                .title(command.getTitle())
                .description(command.getDescription())
                .status(TodoStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Guardar y retornar
        return todoRepository.save(todo);
    }
}