package net.uyltos.todo;

import net.uyltos.todo.task.Task;
import net.uyltos.todo.task.TaskService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ConsoleUI {
    private final TaskService taskService;
    private final Scanner scanner;

    public ConsoleUI(TaskService taskService) {
        this.taskService = taskService;
        this.scanner = new Scanner(System.in);
    }

    private void pause() {
        System.out.println("\nНажмите Enter для продолжения...");
        scanner.nextLine();
    }

    public void start() {
        System.out.println("Hello, User!");
        boolean running = true;

        while (running) {
            printMenu();
            String command = scanner.nextLine().trim();
            boolean shouldPause = true;

            switch (command) {
                case "1":
                    addTaskInteraction();
                    break;
                case "2":
                    showAllTasks();
                    break;
                case "3":
                    showActiveTasks();
                    break;
                case "4":
                    showCompletedTasks();
                    break;
                case "5":
                    showTaskDetailsInteraction();
                    break;
                case "6":
                    markTaskAsInProgressInteraction();
                    break;
                case "7":
                    markTaskAsDoneInteraction();
                    break;
                case "8":
                    deleteTaskInteraction();
                    break;
                case "0":
                    running = false;
                    shouldPause = false;
                    System.out.println("Выход...");
                    break;
                default:
                    System.out.println("Неизвестная команда: " + command);
            }

            if (shouldPause) {
                pause();
            }
        }
    }

    public void printMenu() {
        System.out.println("Меню");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Показать активные задачи");
        System.out.println("4. Показать выполненные задачи");
        System.out.println("5. Показать детали задачи");
        System.out.println("6. Начать выполнение задачи");
        System.out.println("7. Завершить задачу");
        System.out.println("8. Удалить задачу");
        System.out.println("0. Выход");
        System.out.print("Выберите команду: ");
    }

    public void showAllTasks() {
        System.out.println("\n=== Все задачи ===");
        List<Task> tasks = taskService.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("Задачи отсутствуют");
        } else {
            System.out.println("ID  Название                          Статус");
            System.out.println("─── ──────────────────────────────── ──────────");

            for (Task task : tasks) {
                String title = task.title();
                if (title.length() > 30) {
                    title = title.substring(0, 27) + "...";
                }

                String status = task.data().status().getDisplayName();

                System.out.printf("%-3d %-30s %-15s\n",
                        task.id(), title, status);
            }

            System.out.println("\nДля просмотра подробной информации используйте команду 'Показать детали задачи'");
            System.out.println("Всего задач: " + tasks.size());
        }
    }

    public void showActiveTasks() {
        System.out.println("Активные задачи:");
        List<Task> tasks = taskService.getActiveTasks();

        if (tasks.isEmpty()) {
            System.out.println("Активные задачи отсутствуют");
        } else {
            System.out.println("Всего активных задач: " + tasks.size());
            System.out.println("ID  Название                          Статус");
            System.out.println("─── ──────────────────────────────── ──────────────");

            for (Task task : tasks) {
                String title = task.title();
                if (title.length() > 30) {
                    title = title.substring(0, 27) + "...";
                }

                String status = task.data().status().getDisplayName();
                System.out.printf("%-3d %-30s %-15s\n",
                        task.id(), title, status);
            }
        }
    }

    public void addTaskInteraction() {
        while (true) {
            System.out.print("Введите название задачи (или 'отмена' для выхода): ");
            String title = scanner.nextLine().trim();

            if (title.equalsIgnoreCase("отмена")) {
                System.out.println("Операция отменена.");
                return;
            }

            if (title.isEmpty()) {
                System.out.println("Ошибка: название не может быть пустым");
                continue;
            }

            System.out.print("Введите описание задачи (необязательно): ");
            String description = scanner.nextLine().trim();

            try {
                Task newTask = taskService.addTask(title, description.isEmpty() ? null : description);
                System.out.println("Задача создана с ID: " + newTask.id());
                return;
            } catch (Exception ex) {
                System.out.println("Ошибка: " + ex.getMessage());
            }
        }
    }

    public void markTaskAsDoneInteraction() {
        System.out.print("Введите ID задачи для отметки как выполненная: ");

        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Task> result = taskService.markTaskAsDone(id);

            if (result.isPresent()) {
                System.out.println("Задача с ID: " + id + " была отмечена как выполненная");
            } else {
                System.out.println("Задача с ID: " + id + " не найдена или уже выполнена");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Ошибка: введите корректный числовой ID");
        }
    }

    public void deleteTaskInteraction() {
        while (true) {
            System.out.print("Введите ID задачи для удаления: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("отмена")) {
                System.out.println("Операция отменена.");
                return;
            }

            try {
                int id = Integer.parseInt(input);
                boolean deleted = taskService.deleteTask(id);

                if (deleted) {
                    System.out.println("Задача с ID: " + id + " была успешно удалена.");
                } else {
                    System.out.println("Задача с ID: " + id + " не была найдена.");
                }
                return;
            } catch (NumberFormatException ex) {
                System.out.println("Ошибка: введите корректный числовой ID.");
            }
        }
    }

    public void showCompletedTasks() {
        System.out.println("\n=== Выполненные задачи ===");
        List<Task> tasks = taskService.getCompletedTasks();

        if (tasks.isEmpty()) {
            System.out.println("Выполненные задачи отсутствуют");
        } else {
            System.out.println("Всего выполненных задач: " + tasks.size());
            System.out.println("ID  Название                          Статус");
            System.out.println("─── ──────────────────────────────── ──────────────");

            for (Task task : tasks) {
                String title = task.title();
                if (title.length() > 30) {
                    title = title.substring(0, 27) + "...";
                }

                String status = task.data().status().getDisplayName();

                System.out.printf("%-3d %-30s %-15s\n",
                        task.id(), title, status);
            }
        }
    }

    public void markTaskAsInProgressInteraction() {
        System.out.println("Введите ID задачи для отметки как 'В процессе': ");

        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Task> result = taskService.markTaskAsInProgress(id);

            if (result.isPresent()) {
                System.out.println("Задача с ID: " + id + " переведена в статус 'В процессе'");
            } else {
                System.out.println("Задача с ID: " + id + " не найдена или нельзя перевести в статус 'В процессе'");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Ошибка: введите корректный числовой ID");
        }
    }

    private void showTaskDetailsInteraction() {
        System.out.print("Введите ID задачи для просмотра: ");

        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Task> task = taskService.getTaskById(id);

            if (task.isPresent()) {
                showTaskDetails(task.get());
            } else {
                System.out.println("Задача с ID " + id + " не найдена.");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Ошибка: введите корректный числовой ID");
        }
    }

    private void showTaskDetails(Task task) {
        System.out.println("\n=== Детали задачи ===");
        System.out.println("ID: " + task.id());
        System.out.println("Название: " + task.title());

        if (task.description() != null && !task.description().isEmpty()) {
            System.out.println("Описание: " + task.description());
        } else {
            System.out.println("Описание отсутствует.");
        }

        System.out.println("Статус: " + task.data().status().getDisplayName());
        System.out.println("Дата создания: " + task.creationTime());
        System.out.println("────────────────────────────────────");
    }
}

