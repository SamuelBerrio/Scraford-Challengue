package com.credilya.todo.api.mapper;

import com.credilya.todo.api.dto.request.CreateTodoRequest;
import com.credilya.todo.api.dto.request.UpdateTodoRequest;
import com.credilya.todo.api.dto.response.TodoDeletedResponse;
import com.credilya.todo.api.dto.response.TodoResponse;
import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.commands.CreateTodoCommand;
import com.credilya.todo.model.todo.commands.UpdateTodoCommand;
import com.credilya.todo.model.todo.results.TodoDeletedResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TodoApiMapper {

    // Request a Command
    CreateTodoCommand toCommand(CreateTodoRequest request);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    UpdateTodoCommand toCommand(Long id, UpdateTodoRequest request);

    // Domain a Response
    @Mapping(target = "status", expression = "java(todo.getStatus().name())")
    TodoResponse toResponse(Todo todo);

    List<TodoResponse> toResponseList(List<Todo> todos);

    TodoDeletedResponse toResponse(TodoDeletedResult result);

    // Helper para convertir String a Enum
    default TodoStatus mapStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return null;
        }
        return TodoStatus.valueOf(status.toUpperCase());
    }
}