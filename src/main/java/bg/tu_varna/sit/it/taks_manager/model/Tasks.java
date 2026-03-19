package bg.tu_varna.sit.it.taks_manager.model;

import bg.tu_varna.sit.it.taks_manager.exception.TaskNotFoundException;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.*;

@XmlRootElement(name = "tasks")
@XmlAccessorType(XmlAccessType.FIELD)
public class Tasks {
    @XmlElement(name = "task")
    private Set<Task> tasks;

    public Tasks() {
        tasks = new TreeSet<>();
    }

    public boolean addTask(Task task) {
        return tasks.add(task);
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public Task findById(int id) throws Exception {
        return tasks
                .stream()
                .filter(t -> id == t.getId())
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task findTaskById(int id) throws TaskNotFoundException {
        for (Task task : tasks) {
            if(task.getId() == id) {
                return task;
            }
        }
        throw new TaskNotFoundException(id);
    }
}
