package todoapp;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> todos = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Todo List ===");
            System.out.println("1. Add a Task");
            System.out.println("2. List All Tasks");
            System.out.println("3. Delete a Task");
            System.out.println("4. Exit Program");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Enter Task:");
                    String todo = scanner.nextLine();

                    if (!todo.trim().isEmpty()) {
                        todos.add(todo);
                        System.out.println("Task added successfully!");
                    } else {
                        System.out.println("Task cannot be empty!");
                    }
                    break;
                case "2":
                    if (todos.isEmpty()) {
                        System.out.println("No tasks to show.");
                    } else {
                        for (int i = 0; i < todos.size(); i++) {
                            System.out.println((i + 1) + ". " + todos.get(i));
                        }
                    }
                    break;
                case "3":
                    if (todos.isEmpty()) {
                        System.out.println("No tasks to delete.");
                    } else {
                        System.out.println("Your tasks:");
                        for (int i = 0; i < todos.size(); i++) {
                            System.out.println((i + 1) + ". " + todos.get(i));
                        }
                        System.out.println("Choose the number of the task:");
                        try {
                            int index = Integer.parseInt(scanner.nextLine()) - 1;
                            if (index >= 0 && index < todos.size()) {
                                String removed = todos.remove(index);
                                System.out.println("Task removed: " + removed);
                            } else {
                                System.out.println("Invalid number.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number");
                        }
                    }
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice!");

            }
        }
    }
}