package com.credilya.todo.usecase.createtodo;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.commands.CreateTodoCommand;
import com.credilya.todo.model.todo.exceptions.TodoAlreadyExistsException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateTodoUseCaseTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private CreateTodoUseCase createTodoUseCase;

    private CreateTodoCommand command;

    @BeforeEach
    void setUp() {
        command = CreateTodoCommand.builder()
                .title("Test Todo")
                .description("Test Description")
                .build();
    }

    @Test
    void execute_shouldCreateTodoSuccessfully() {
        // Given
        when(todoRepository.existsByTitle(command.getTitle())).thenReturn(false);

        Todo savedTodo = Todo.builder()
                .id(1L)
                .title(command.getTitle())
                .description(command.getDescription())
                .status(TodoStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        when(todoRepository.save(any(Todo.class))).thenReturn(savedTodo);

        // When
        Todo result = createTodoUseCase.execute(command);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test Todo", result.getTitle());
        assertEquals("Test Description", result.getDescription());
        assertEquals(TodoStatus.PENDING, result.getStatus());
        assertNotNull(result.getCreatedAt());
        assertNotNull(result.getUpdatedAt());

        verify(todoRepository).existsByTitle(command.getTitle());
        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    void execute_shouldThrowException_whenTodoAlreadyExists() {
        // Given
        when(todoRepository.existsByTitle(command.getTitle())).thenReturn(true);

        // When & Then
        TodoAlreadyExistsException exception = assertThrows(
                TodoAlreadyExistsException.class,
                () -> createTodoUseCase.execute(command)
        );

        assertTrue(exception.getMessage().contains("Test Todo"));
        verify(todoRepository).existsByTitle(command.getTitle());
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void execute_shouldCreateTodoWithNullDescription() {
        // Given
        CreateTodoCommand commandWithoutDescription = CreateTodoCommand.builder()
                .title("Test Todo")
                .description(null)
                .build();

        when(todoRepository.existsByTitle(commandWithoutDescription.getTitle())).thenReturn(false);

        Todo savedTodo = Todo.builder()
                .id(1L)
                .title(commandWithoutDescription.getTitle())
                .description(null)
                .status(TodoStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        when(todoRepository.save(any(Todo.class))).thenReturn(savedTodo);

        // When
        Todo result = createTodoUseCase.execute(commandWithoutDescription);

        // Then
        assertNotNull(result);
        assertNull(result.getDescription());
        verify(todoRepository).save(any(Todo.class));
    }
}
