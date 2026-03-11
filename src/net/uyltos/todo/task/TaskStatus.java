package net.uyltos.todo.task;

public enum TaskStatus {
    NEW("[+]", "Новая"),
    IN_PROGRESS("[-]", "В процессе"),
    DONE("[x]", "Завершена");
    private final String icon;
    private final String description;

    TaskStatus(String icon, String description) {
        this.icon = icon;
        this.description = description;
    }

    public String getDisplayName() {
        return icon + " " + description;
    }
}
