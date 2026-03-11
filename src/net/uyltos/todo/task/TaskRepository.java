package net.uyltos.todo.task;

import java.util.*;

public class TaskRepository {
    private final Map<Integer, Task> tasks = new HashMap<>();
    private static int nextId = 1;

    public Task add(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Задача не может быть null");
        }

        int taskId = nextId++;
        Task taskWithId = new Task(taskId, task.title(), task.description(), task.data(), task.creationTime());
        tasks.put(taskId, taskWithId);
        return taskWithId;
    }

    public Optional<Task> findById(int id) {
        Task temp = tasks.get(id);
        if (temp != null) {
            return Optional.of(new Task(temp));
        } else return Optional.empty();
    }

    public List<Task> findAll() {
        return tasks.values().stream().toList();
    }

    public boolean update(Task task) {
        if (task == null || !tasks.containsKey(task.id())) {
            return false;
        }

        tasks.put(task.id(), new Task(task));
        return true;
    }

    public boolean delete(int id) {
        return tasks.remove(id) != null;
    }

    public List<Task> findByStatus(TaskStatus status) {
        return tasks.values().stream().filter(t -> t.data().status() == status).toList();
    }
}