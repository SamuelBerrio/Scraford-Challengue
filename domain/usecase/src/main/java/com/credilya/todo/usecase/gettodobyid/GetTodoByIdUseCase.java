package com.credilya.todo.usecase.gettodobyid;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.exceptions.TodoNotFoundException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import com.credilya.todo.model.todo.queries.GetTodoByIdQuery;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetTodoByIdUseCase {
    private final TodoRepository todoRepository;

    public Todo execute(GetTodoByIdQuery query) {
        return todoRepository.findById(query.getId())
                .orElseThrow(() -> new TodoNotFoundException(query.getId()));
    }
}