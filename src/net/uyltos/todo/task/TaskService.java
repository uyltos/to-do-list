package net.uyltos.todo.task;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public List<Task> getActiveTasks() {
        List<Task> activeTasks = new ArrayList<>();
        activeTasks.addAll(repository.findByStatus(TaskStatus.NEW));
        activeTasks.addAll(repository.findByStatus(TaskStatus.IN_PROGRESS));

        return activeTasks;
    }

    public List<Task> getCompletedTasks() {
        return repository.findByStatus(TaskStatus.DONE);
    }

    public Task addTask(String title, String description) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Название не может быть пустым.");
        }

        if (title.length() > 100) {
            throw new IllegalArgumentException("Название не может превышать 100 символов.");
        }

        return repository.add(new Task(title, description));
    }

    public boolean deleteTask(int id) {
        return repository.delete(id);
    }

    public Optional<Task> markTaskAsDone(int id) {
        Optional<Task> optionalTask = repository.findById(id);
        if (optionalTask.isEmpty()) {
            return Optional.empty();
        }

        Task task = optionalTask.get();
        TaskData data = task.data();
        if (data.status() == TaskStatus.DONE) {
            return Optional.empty();
        }

        data.status(TaskStatus.DONE);
        boolean updated = repository.update(task);

        if (updated) {
            return Optional.of(task);
        } else {
            return Optional.empty();
        }
    }

    public Optional<Task> markTaskAsInProgress(int id) {
        Optional<Task> optionalTask = repository.findById(id);
        if (optionalTask.isEmpty()) {
            return Optional.empty();
        }

        Task task = optionalTask.get();
        TaskData data = task.data();
        if (data.status() != TaskStatus.NEW) {
            return Optional.empty();
        }

        data.status(TaskStatus.IN_PROGRESS);
        boolean updated = repository.update(task);
        if (updated) {
            return Optional.of(task);
        } else {
            return Optional.empty();
        }
    }

    public Optional<Task> getTaskById(int id) {
        return repository.findById(id);
    }
}
