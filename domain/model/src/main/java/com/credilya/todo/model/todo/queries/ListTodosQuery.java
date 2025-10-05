package com.credilya.todo.model.todo.queries;

import com.credilya.todo.model.todo.TodoStatus;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ListTodosQuery {
    TodoStatus status;
}