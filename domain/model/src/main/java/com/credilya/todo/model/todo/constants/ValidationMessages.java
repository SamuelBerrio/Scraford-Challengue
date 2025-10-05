package com.credilya.todo.model.todo.constants;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ValidationMessages {
    TITLE_REQUIRED("Title is required"),
    TITLE_MAX_LENGTH("Title must not exceed " + TodoConstants.MAX_TITLE_LENGTH + " characters"),
    DESCRIPTION_MAX_LENGTH("Description must not exceed " + TodoConstants.MAX_DESCRIPTION_LENGTH + " characters"),
    STATUS_PATTERN("Status must be PENDING, IN_PROGRESS, or COMPLETED");

    private final String message;
}
