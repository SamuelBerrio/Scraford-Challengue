package com.credilya.todo.model.todo.queries;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class GetTodoByIdQuery {
    Long id;
}