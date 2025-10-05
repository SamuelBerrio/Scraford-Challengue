package com.credilya.todo.usecase.listtodos;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import com.credilya.todo.model.todo.queries.ListTodosQuery;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListTodosUseCase {
    private final TodoRepository todoRepository;

    public List<Todo> execute(ListTodosQuery query) {
        // Si viene un filtro de status, usarlo
        if (query.getStatus() != null) {
            return todoRepository.findByStatus(query.getStatus());
        }
        // Si no, traer todos
        return todoRepository.findAll();
    }
}