package net.uyltos.todo.task;

public class TaskData {
    private TaskStatus status;

    public TaskData(TaskStatus status) {
        this.status = status;
    }

    public TaskStatus status() {
        return status;
    }

    public void status(TaskStatus status) {
        this.status = status;
    }
}
