package com.credilya.todo.usecase.gettodobyid;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.exceptions.TodoNotFoundException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import com.credilya.todo.model.todo.queries.GetTodoByIdQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetTodoByIdUseCaseTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private GetTodoByIdUseCase getTodoByIdUseCase;

    private Todo todo;
    private GetTodoByIdQuery query;

    @BeforeEach
    void setUp() {
        todo = Todo.builder()
                .id(1L)
                .title("Test Todo")
                .description("Test Description")
                .status(TodoStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        query = GetTodoByIdQuery.builder()
                .id(1L)
                .build();
    }

    @Test
    void execute_shouldReturnTodo_whenTodoExists() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));

        // When
        Todo result = getTodoByIdUseCase.execute(query);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test Todo", result.getTitle());
        assertEquals("Test Description", result.getDescription());
        assertEquals(TodoStatus.PENDING, result.getStatus());

        verify(todoRepository).findById(1L);
    }

    @Test
    void execute_shouldThrowException_whenTodoNotFound() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        TodoNotFoundException exception = assertThrows(
                TodoNotFoundException.class,
                () -> getTodoByIdUseCase.execute(query)
        );

        assertTrue(exception.getMessage().contains("1"));
        verify(todoRepository).findById(1L);
    }
}
