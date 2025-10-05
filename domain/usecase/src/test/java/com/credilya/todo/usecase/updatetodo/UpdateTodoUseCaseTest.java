package com.credilya.todo.usecase.updatetodo;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.commands.UpdateTodoCommand;
import com.credilya.todo.model.todo.exceptions.TodoAlreadyExistsException;
import com.credilya.todo.model.todo.exceptions.TodoNotFoundException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateTodoUseCaseTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private UpdateTodoUseCase updateTodoUseCase;

    private Todo existingTodo;
    private UpdateTodoCommand command;

    @BeforeEach
    void setUp() {
        existingTodo = Todo.builder()
                .id(1L)
                .title("Original Title")
                .description("Original Description")
                .status(TodoStatus.PENDING)
                .createdAt(LocalDateTime.now().minusDays(1))
                .updatedAt(LocalDateTime.now().minusDays(1))
                .build();

        command = UpdateTodoCommand.builder()
                .id(1L)
                .title("Updated Title")
                .description("Updated Description")
                .status(TodoStatus.IN_PROGRESS)
                .build();
    }

    @Test
    void execute_shouldUpdateTodoSuccessfully() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.of(existingTodo));
        when(todoRepository.existsByTitle("Updated Title")).thenReturn(false);

        Todo updatedTodo = existingTodo.toBuilder()
                .title("Updated Title")
                .description("Updated Description")
                .status(TodoStatus.IN_PROGRESS)
                .updatedAt(LocalDateTime.now())
                .build();

        when(todoRepository.save(any(Todo.class))).thenReturn(updatedTodo);

        // When
        Todo result = updateTodoUseCase.execute(command);

        // Then
        assertNotNull(result);
        assertEquals("Updated Title", result.getTitle());
        assertEquals("Updated Description", result.getDescription());
        assertEquals(TodoStatus.IN_PROGRESS, result.getStatus());

        verify(todoRepository).findById(1L);
        verify(todoRepository).existsByTitle("Updated Title");
        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    void execute_shouldThrowException_whenTodoNotFound() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        TodoNotFoundException exception = assertThrows(
                TodoNotFoundException.class,
                () -> updateTodoUseCase.execute(command)
        );

        assertTrue(exception.getMessage().contains("1"));
        verify(todoRepository).findById(1L);
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void execute_shouldThrowException_whenTitleAlreadyExists() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.of(existingTodo));
        when(todoRepository.existsByTitle("Updated Title")).thenReturn(true);

        // When & Then
        TodoAlreadyExistsException exception = assertThrows(
                TodoAlreadyExistsException.class,
                () -> updateTodoUseCase.execute(command)
        );

        assertTrue(exception.getMessage().contains("Updated Title"));
        verify(todoRepository).findById(1L);
        verify(todoRepository).existsByTitle("Updated Title");
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void execute_shouldUpdateOnlyProvidedFields() {
        // Given
        UpdateTodoCommand partialCommand = UpdateTodoCommand.builder()
                .id(1L)
                .status(TodoStatus.COMPLETED)
                .build();

        when(todoRepository.findById(1L)).thenReturn(Optional.of(existingTodo));

        Todo updatedTodo = existingTodo.toBuilder()
                .status(TodoStatus.COMPLETED)
                .updatedAt(LocalDateTime.now())
                .build();

        when(todoRepository.save(any(Todo.class))).thenReturn(updatedTodo);

        // When
        Todo result = updateTodoUseCase.execute(partialCommand);

        // Then
        assertNotNull(result);
        assertEquals("Original Title", result.getTitle());
        assertEquals("Original Description", result.getDescription());
        assertEquals(TodoStatus.COMPLETED, result.getStatus());

        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    void execute_shouldNotCheckTitleUniqueness_whenTitleNotChanged() {
        // Given
        UpdateTodoCommand sameTitle = UpdateTodoCommand.builder()
                .id(1L)
                .title("Original Title")
                .description("New Description")
                .build();

        when(todoRepository.findById(1L)).thenReturn(Optional.of(existingTodo));

        Todo updatedTodo = existingTodo.toBuilder()
                .description("New Description")
                .updatedAt(LocalDateTime.now())
                .build();

        when(todoRepository.save(any(Todo.class))).thenReturn(updatedTodo);

        // When
        Todo result = updateTodoUseCase.execute(sameTitle);

        // Then
        assertNotNull(result);
        verify(todoRepository).findById(1L);
        verify(todoRepository, never()).existsByTitle(any());
        verify(todoRepository).save(any(Todo.class));
    }
}
