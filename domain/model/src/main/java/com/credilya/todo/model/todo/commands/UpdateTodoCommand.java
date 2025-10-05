package com.credilya.todo.model.todo.commands;

import com.credilya.todo.model.todo.TodoStatus;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateTodoCommand {
    Long id;
    String title;
    String description;
    TodoStatus status;
}