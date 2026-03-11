import net.uyltos.todo.ConsoleUI;
import net.uyltos.todo.task.TaskRepository;
import net.uyltos.todo.task.TaskService;

public static void main() {
    TaskRepository repository = new TaskRepository();
    TaskService service = new TaskService(repository);
    ConsoleUI ui = new ConsoleUI(service);
    ui.start();
}