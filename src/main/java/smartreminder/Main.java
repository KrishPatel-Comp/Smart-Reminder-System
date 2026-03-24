package smartreminder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        ReminderThread reminder = new ReminderThread(manager);
        reminder.start();

        while (true) {
            try {
                System.out.print("\nEnter task name: ");
                String name = sc.nextLine();

                System.out.print("Enter delay (seconds): ");
                int delay = sc.nextInt();
                sc.nextLine();

                manager.addTask(name, delay);
                System.out.println("✅ Task added!");

            } catch (Exception e) {
                System.out.println("❌ Invalid input. Try again.");
                sc.nextLine();
            }
        }
    }
}