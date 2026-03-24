package smartreminder;

public class ReminderThread extends Thread {

    private TaskManager manager;

    public ReminderThread(TaskManager manager) {
        this.manager = manager;
    }

    public void run() {
        while (true) {
            long currentTime = System.currentTimeMillis();

            for (Task task : manager.getTasks()) {
                if (!task.isDone && currentTime >= task.triggerTime) {
                    System.out.println("\n🔔 Reminder: " + task.name);
                    task.isDone = true;
                }
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}