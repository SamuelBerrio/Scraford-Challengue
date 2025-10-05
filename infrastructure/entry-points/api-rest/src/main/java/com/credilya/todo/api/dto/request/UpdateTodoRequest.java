package com.credilya.todo.api.dto.request;

import com.credilya.todo.model.todo.constants.TodoConstants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTodoRequest {

    @Size(max = TodoConstants.MAX_TITLE_LENGTH, message = "Title must not exceed " + TodoConstants.MAX_TITLE_LENGTH + " characters")
    private String title;

    @Size(max = TodoConstants.MAX_DESCRIPTION_LENGTH, message = "Description must not exceed " + TodoConstants.MAX_DESCRIPTION_LENGTH + " characters")
    private String description;

    @Pattern(regexp = "PENDING|IN_PROGRESS|COMPLETED", message = "Status must be PENDING, IN_PROGRESS, or COMPLETED")
    private String status;
}