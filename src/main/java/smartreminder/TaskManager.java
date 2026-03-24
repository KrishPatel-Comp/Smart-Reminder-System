package smartreminder;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(String name, int delay) {
        Task task = new Task(name, delay);
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }
}