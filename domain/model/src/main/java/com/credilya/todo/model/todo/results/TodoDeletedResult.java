package com.credilya.todo.model.todo.results;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TodoDeletedResult {
    Long id;
    String message;
}