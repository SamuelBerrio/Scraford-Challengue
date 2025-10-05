package com.credilya.todo.model.todo.constants;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExceptionMessages {
    TODO_ALREADY_EXISTS("Todo with title '%s' already exists"),
    TODO_NOT_FOUND("Todo with id '%s' not found"),
    INVALID_TODO_STATUS("Invalid status '%s' for todo"),
    TODO_DELETED_SUCCESSFULLY("Todo successfully deleted"),
    UNEXPECTED_ERROR("An unexpected error occurred");

    private final String message;
}