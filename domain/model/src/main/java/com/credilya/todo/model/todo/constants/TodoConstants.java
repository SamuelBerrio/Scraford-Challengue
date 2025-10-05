package com.credilya.todo.model.todo.constants;

public final class TodoConstants {
    public static final int MAX_TITLE_LENGTH = 100;
    public static final int MAX_DESCRIPTION_LENGTH = 500;
    public static final String TODO_ENTITY = "Todo";

    private TodoConstants() {
        throw new IllegalStateException("Utility class");
    }
}