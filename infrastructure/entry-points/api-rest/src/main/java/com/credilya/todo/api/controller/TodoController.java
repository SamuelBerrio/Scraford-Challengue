package com.credilya.todo.api.controller;

import com.credilya.todo.api.dto.request.CreateTodoRequest;
import com.credilya.todo.api.dto.request.UpdateTodoRequest;
import com.credilya.todo.api.dto.response.TodoDeletedResponse;
import com.credilya.todo.api.dto.response.TodoResponse;
import com.credilya.todo.api.mapper.TodoApiMapper;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.commands.DeleteTodoCommand;
import com.credilya.todo.model.todo.queries.GetTodoByIdQuery;
import com.credilya.todo.model.todo.queries.ListTodosQuery;
import com.credilya.todo.usecase.createtodo.CreateTodoUseCase;
import com.credilya.todo.usecase.deletetodo.DeleteTodoUseCase;
import com.credilya.todo.usecase.gettodobyid.GetTodoByIdUseCase;
import com.credilya.todo.usecase.listtodos.ListTodosUseCase;
import com.credilya.todo.usecase.updatetodo.UpdateTodoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final CreateTodoUseCase createTodoUseCase;
    private final GetTodoByIdUseCase getTodoByIdUseCase;
    private final UpdateTodoUseCase updateTodoUseCase;
    private final DeleteTodoUseCase deleteTodoUseCase;
    private final ListTodosUseCase listTodosUseCase;
    private final TodoApiMapper mapper;

    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(@Valid @RequestBody CreateTodoRequest request) {
        var command = mapper.toCommand(request);
        var todo = createTodoUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(todo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTodoById(@PathVariable Long id) {
        var query = GetTodoByIdQuery.builder().id(id).build();
        var todo = getTodoByIdUseCase.execute(query);
        return ResponseEntity.ok(mapper.toResponse(todo));
    }

    @GetMapping
    public ResponseEntity<List<TodoResponse>> listTodos(
            @RequestParam(required = false) String status) {
        TodoStatus todoStatus = null;
        if (status != null && !status.isEmpty()) {
            todoStatus = TodoStatus.valueOf(status.toUpperCase());
        }
        var query = ListTodosQuery.builder().status(todoStatus).build();
        var todos = listTodosUseCase.execute(query);
        return ResponseEntity.ok(mapper.toResponseList(todos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTodoRequest request) {
        var command = mapper.toCommand(id, request);
        var todo = updateTodoUseCase.execute(command);
        return ResponseEntity.ok(mapper.toResponse(todo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TodoDeletedResponse> deleteTodo(@PathVariable Long id) {
        var command = DeleteTodoCommand.builder().id(id).build();
        var result = deleteTodoUseCase.execute(command);
        return ResponseEntity.ok(mapper.toResponse(result));
    }
}