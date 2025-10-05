package com.credilya.todo.model.todo.constants;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LogMessages {
    TODO_CREATED("Todo created with id: {}"),
    TODO_UPDATED("Todo updated with id: {}"),
    TODO_DELETED("Todo deleted with id: {}"),
    TODO_FOUND("Todo found with id: {}"),
    TODOS_LISTED("Listed {} todos"),
    TODOS_LISTED_BY_STATUS("Listed {} todos with status: {}"),
    TODO_VALIDATION_FAILED("Todo validation failed: {}"),
    TODO_ALREADY_EXISTS("Todo already exists with title: {}"),
    TODO_NOT_FOUND("Todo not found with id: {}");

    private final String message;
}
