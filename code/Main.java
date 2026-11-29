import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    //Main method, initializes variables and runs methods
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        SwingUtilities.invokeLater(() -> {
            TaskManagerGUI gui = new TaskManagerGUI(tasks);
        });

    }


    //Prompts the user to add any number of tasks to the list, User enters "Done" when list is finished
    public static void addTask(ArrayList<Task> tasks,Scanner scanner){
        String input;
        while (true) {
            System.out.println("Enter a new task: ");
            input = scanner.nextLine();
            if (input.isEmpty() || input.isBlank()) {
                System.out.println("Error, try again");
            } else if (input.equalsIgnoreCase("Done")) {
                break;
            } else {
                Task newtask = new Task(input);
                tasks.add(newtask);
            }
        }
    }
    

    //Prompts the user to remove a task line, removes that task, and displays the edited list
    public static void removeTask(ArrayList<Task> tasks, Scanner scanner){
        if (!(tasks.isEmpty())) {
            System.out.println("Enter the number of tasks you want to remove:");
            int num = 0;
            while (true) {
                if (!scanner.hasNextInt()) {
                    System.out.println("Error, Please enter a number.");
                    scanner.next();
                    continue;
                } else {
                    num = scanner.nextInt();
                    scanner.nextLine();
                }

                if (num > tasks.size() || num <= 0) {
                    System.out.println("Invalid task number.");
                    continue;
                } else {
                    break;
                }


            }
            tasks.remove(num - 1);
            displayTasks(tasks);
        }
        else{
            System.out.println("There are no tasks to remove.");
        }


    }



    }






