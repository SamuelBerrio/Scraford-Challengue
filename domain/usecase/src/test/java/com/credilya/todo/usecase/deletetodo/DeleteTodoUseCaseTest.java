package com.credilya.todo.usecase.deletetodo;

import com.credilya.todo.model.todo.Todo;
import com.credilya.todo.model.todo.TodoStatus;
import com.credilya.todo.model.todo.commands.DeleteTodoCommand;
import com.credilya.todo.model.todo.exceptions.TodoNotFoundException;
import com.credilya.todo.model.todo.gateways.TodoRepository;
import com.credilya.todo.model.todo.results.TodoDeletedResult;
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
class DeleteTodoUseCaseTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private DeleteTodoUseCase deleteTodoUseCase;

    private Todo todo;
    private DeleteTodoCommand command;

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

        command = DeleteTodoCommand.builder()
                .id(1L)
                .build();
    }

    @Test
    void execute_shouldDeleteTodoSuccessfully() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));
        doNothing().when(todoRepository).deleteById(1L);

        // When
        TodoDeletedResult result = deleteTodoUseCase.execute(command);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertNotNull(result.getMessage());
        assertTrue(result.getMessage().contains("successfully"));

        verify(todoRepository).findById(1L);
        verify(todoRepository).deleteById(1L);
    }

    @Test
    void execute_shouldThrowException_whenTodoNotFound() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        TodoNotFoundException exception = assertThrows(
                TodoNotFoundException.class,
                () -> deleteTodoUseCase.execute(command)
        );

        assertTrue(exception.getMessage().contains("1"));
        verify(todoRepository).findById(1L);
        verify(todoRepository, never()).deleteById(anyLong());
    }
}
