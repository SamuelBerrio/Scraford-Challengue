package com.credilya.todo.usecase.updatetodo;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.commands.UpdateTodoCommand;
import com.credilya.todo.model.todo.exceptions.TodoAlreadyExistsException;
import com.credilya.todo.model.todo.exceptions.TodoNotFoundException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class UpdateTodoUseCase {
    private final TodoRepository todoRepository;

    public Todo execute(UpdateTodoCommand command) {
        // Buscar el todo existente
        Todo existingTodo = todoRepository.findById(command.getId())
                .orElseThrow(() -> new TodoNotFoundException(command.getId()));

        // Validar unicidad del título si se está actualizando
        if (command.getTitle() != null && !command.getTitle().equals(existingTodo.getTitle())) {
            if (todoRepository.existsByTitle(command.getTitle())) {
                throw new TodoAlreadyExistsException(command.getTitle());
            }
        }

        // Actualizar solo los campos que vienen en el command
        Todo updatedTodo = existingTodo.toBuilder()
                .title(command.getTitle() != null ? command.getTitle() : existingTodo.getTitle())
                .description(command.getDescription() != null ? command.getDescription() : existingTodo.getDescription())
                .status(command.getStatus() != null ? command.getStatus() : existingTodo.getStatus())
                .updatedAt(LocalDateTime.now())
                .build();

        return todoRepository.save(updatedTodo);
    }
}