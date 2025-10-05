package com.credilya.todo.model.todo;

import lombok.Builder;
import lombok.Value;
import java.time.LocalDateTime;

@Value
@Builder(toBuilder = true)
public class Todo {
    Long id;
    String title;
    String description;
    TodoStatus status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}