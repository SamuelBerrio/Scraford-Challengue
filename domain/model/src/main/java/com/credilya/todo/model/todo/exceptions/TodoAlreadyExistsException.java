package com.credilya.todo.model.todo.exceptions;

import com.credilya.todo.model.todo.constants.ExceptionMessages;

public class TodoAlreadyExistsException extends RuntimeException {
    public TodoAlreadyExistsException(String title) {
        super(String.format(ExceptionMessages.TODO_ALREADY_EXISTS.getMessage(), title));
    }
}