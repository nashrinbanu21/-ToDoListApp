import java.io.*;
import java.util.*;

// Task Class
class Task {
    private String title;
    private boolean isDone;

    public Task(String title) {
        this.title = title;
        this.isDone = false;
    }

    public void markDone() {
        this.isDone = true;
    }

    public boolean isDone() {
        return isDone;
    }

    public String getTitle() {
        return title;
    }

    public String toString() {
        return (isDone ? "[X] " : "[ ] ") + title;
    }
}

public class ToDoListApp {

    private static final String FILE_NAME = "tasks.txt";
    private static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        loadTasks();  // load saved tasks from file
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- To-Do List ---");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. Delete Task");
            System.out.println("4. View All Tasks");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // clear buffer

            switch (choice) {
                case 1:
                    addTask(sc);
                    break;
                case 2:
                    markTaskDone(sc);
                    break;
                case 3:
                    deleteTask(sc);
                    break;
                case 4:
                    viewTasks();
                    break;
                case 5:
                    saveTasks();
                    System.out.println("Tasks saved! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add Task
    private static void addTask(Scanner sc) {
        System.out.print("Enter task: ");
        String title = sc.nextLine();
        tasks.add(new Task(title));
        saveTasks();
        System.out.println("Task added!");
    }

    // Mark Task Done
    private static void markTaskDone(Scanner sc) {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to mark done: ");
        int num = sc.nextInt();

        if (num < 1 || num > tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        tasks.get(num - 1).markDone();
        saveTasks();
        System.out.println("Task marked as done!");
    }

    // Delete Task
    private static void deleteTask(Scanner sc) {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to delete: ");
        int num = sc.nextInt();

        if (num < 1 || num > tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        tasks.remove(num - 1);
        saveTasks();
        System.out.println("Task deleted!");
    }

    // View Tasks
    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available!");
            return;
        }

        int i = 1;
        for (Task t : tasks) {
            System.out.println(i++ + ". " + t);
        }
    }

    // Save Tasks to File
    private static void saveTasks() {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (Task t : tasks) {
                fw.write(t.getTitle() + "," + t.isDone() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks!");
        }
    }

    // Load Tasks from File
    private static void loadTasks() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Task t = new Task(data[0]);
                if (Boolean.parseBoolean(data[1])) t.markDone();
                tasks.add(t);
            }

        } catch (FileNotFoundException e) {
            // First run: no file yet
        } catch (Exception e) {
            System.out.println("Error loading tasks!");
        }
    }
}
