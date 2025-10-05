package com.credilya.todo.jpa.mapper;

import com.credilya.todo.jpa.entity.TodoEntity;
import com.credilya.todo.model.todo.Todo;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TodoEntityMapper {
    Todo toDomain(TodoEntity entity);
    TodoEntity toEntity(Todo todo);
    List<Todo> toDomainList(List<TodoEntity> entities);
}