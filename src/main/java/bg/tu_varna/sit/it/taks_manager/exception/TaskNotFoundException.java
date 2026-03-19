package bg.tu_varna.sit.it.taks_manager.exception;

public class TaskNotFoundException extends Exception {
    public TaskNotFoundException(int id) {
        super("Task not found with id " + id);
    }
}
