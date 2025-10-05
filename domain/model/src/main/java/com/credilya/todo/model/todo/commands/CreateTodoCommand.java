package com.credilya.todo.model.todo.commands;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateTodoCommand {
    String title;
    String description;
}