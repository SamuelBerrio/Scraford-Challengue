package com.credilya.todo.model.todo.exceptions;

import com.credilya.todo.model.todo.constants.ExceptionMessages;

public class TodoNotFoundException extends RuntimeException {
    public TodoNotFoundException(Long id) {
        super(String.format(ExceptionMessages.TODO_NOT_FOUND.getMessage(), id));
    }
}