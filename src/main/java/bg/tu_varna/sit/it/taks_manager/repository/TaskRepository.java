package bg.tu_varna.sit.it.taks_manager.repository;

import bg.tu_varna.sit.it.taks_manager.model.Task;
import bg.tu_varna.sit.it.taks_manager.model.Tasks;

public class TaskRepository {

    private static TaskRepository instance;
    private final Tasks tasks;

    private TaskRepository() {
        tasks = new Tasks();
    }

    public static TaskRepository getInstance() {
        if (instance == null) {
            instance = new TaskRepository();
        }
        return instance;
    }

    public boolean create(Task task) {
        return tasks.addTask(task);
    }

    public Task findById(int id) throws Exception {
        return tasks.findById(id);
    }

    public Tasks getTasks() {
        return tasks;
    }
}
