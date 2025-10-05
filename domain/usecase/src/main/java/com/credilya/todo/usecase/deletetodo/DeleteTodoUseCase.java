package com.credilya.todo.usecase.deletetodo;

import com.credilya.todo.model.todo.commands.DeleteTodoCommand;
import com.credilya.todo.model.todo.constants.ExceptionMessages;
import com.credilya.todo.model.todo.exceptions.TodoNotFoundException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import com.credilya.todo.model.todo.results.TodoDeletedResult;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteTodoUseCase {
    private final TodoRepository todoRepository;

    public TodoDeletedResult execute(DeleteTodoCommand command) {
        // Validar que exista y eliminar
        todoRepository.findById(command.getId())
                .orElseThrow(() -> new TodoNotFoundException(command.getId()));

        todoRepository.deleteById(command.getId());

        // Retornar resultado
        return TodoDeletedResult.builder()
                .id(command.getId())
                .message(ExceptionMessages.TODO_DELETED_SUCCESSFULLY.getMessage())
                .build();
    }
}