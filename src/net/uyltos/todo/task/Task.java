package net.uyltos.todo.task;

import java.time.Instant;

public record Task(int id, String title, String description, TaskData data, Instant creationTime) {

    public Task(String title, String description) {
        this(-1, title, description, new TaskData(TaskStatus.NEW), Instant.now());
    }

    public Task(Task other) {
        if (other == null) {
            throw new IllegalArgumentException("Оригинальная задача не может быть null");
        }

        this(other.id, other.title, other.description, other.data, other.creationTime);
    }
}
