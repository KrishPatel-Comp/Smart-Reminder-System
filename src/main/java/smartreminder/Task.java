package smartreminder;

public class Task {
    String name;
    long triggerTime;
    boolean isDone;

    public Task(String name, int delaySeconds) {
        if (delaySeconds < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }

        this.name = name;
        this.triggerTime = System.currentTimeMillis() + delaySeconds * 1000;
        this.isDone = false;
    }
}