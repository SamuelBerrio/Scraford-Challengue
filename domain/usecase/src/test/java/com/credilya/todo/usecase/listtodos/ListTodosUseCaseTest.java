package com.credilya.todo.usecase.listtodos;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import com.credilya.todo.model.todo.queries.ListTodosQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListTodosUseCaseTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private ListTodosUseCase listTodosUseCase;

    private List<Todo> todos;

    @BeforeEach
    void setUp() {
        Todo todo1 = Todo.builder()
                .id(1L)
                .title("Todo 1")
                .description("Description 1")
                .status(TodoStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Todo todo2 = Todo.builder()
                .id(2L)
                .title("Todo 2")
                .description("Description 2")
                .status(TodoStatus.IN_PROGRESS)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Todo todo3 = Todo.builder()
                .id(3L)
                .title("Todo 3")
                .description("Description 3")
                .status(TodoStatus.COMPLETED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        todos = Arrays.asList(todo1, todo2, todo3);
    }

    @Test
    void execute_shouldReturnAllTodos_whenNoStatusFilter() {
        // Given
        ListTodosQuery query = ListTodosQuery.builder()
                .status(null)
                .build();

        when(todoRepository.findAll()).thenReturn(todos);

        // When
        List<Todo> result = listTodosUseCase.execute(query);

        // Then
        assertNotNull(result);
        assertEquals(3, result.size());

        verify(todoRepository).findAll();
        verify(todoRepository, never()).findByStatus(any());
    }

    @Test
    void execute_shouldReturnFilteredTodos_whenStatusProvided() {
        // Given
        ListTodosQuery query = ListTodosQuery.builder()
                .status(TodoStatus.PENDING)
                .build();

        List<Todo> pendingTodos = List.of(todos.get(0));
        when(todoRepository.findByStatus(TodoStatus.PENDING)).thenReturn(pendingTodos);

        // When
        List<Todo> result = listTodosUseCase.execute(query);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(TodoStatus.PENDING, result.get(0).getStatus());

        verify(todoRepository).findByStatus(TodoStatus.PENDING);
        verify(todoRepository, never()).findAll();
    }

    @Test
    void execute_shouldReturnEmptyList_whenNoTodosFound() {
        // Given
        ListTodosQuery query = ListTodosQuery.builder()
                .status(null)
                .build();

        when(todoRepository.findAll()).thenReturn(List.of());

        // When
        List<Todo> result = listTodosUseCase.execute(query);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(todoRepository).findAll();
    }

    @Test
    void execute_shouldReturnEmptyList_whenNoTodosMatchStatus() {
        // Given
        ListTodosQuery query = ListTodosQuery.builder()
                .status(TodoStatus.COMPLETED)
                .build();

        when(todoRepository.findByStatus(TodoStatus.COMPLETED)).thenReturn(List.of());

        // When
        List<Todo> result = listTodosUseCase.execute(query);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(todoRepository).findByStatus(TodoStatus.COMPLETED);
    }
}
