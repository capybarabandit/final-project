import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class TaskManagerGUI {

    private ArrayList<Task> tasks;
    private TaskFileManager fileManager;
    private JTextArea taskDisplay;
    private JTextField taskInput;
    private JTextField completeInput;
    private JTextField removeInput;

    public TaskManagerGUI(ArrayList<Task> tasks, TaskFileManager fileManager) {

        this.tasks = tasks;
        this.fileManager = fileManager;
        //Create the frame with a window title
        JFrame frame = new JFrame("My To-Do List");

        //Exit the program when the user closes the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create a panel and add components to it
        JPanel inputpanel = new JPanel();
        JPanel taskpanel = new JPanel();
        JLabel label = new JLabel("Add a new Task:");
        inputpanel.add(label);

        //Add the panel to the frame
        frame.setLayout(new BorderLayout());
        frame.add(inputpanel, BorderLayout.NORTH);
        frame.add(taskpanel, BorderLayout.CENTER);

        //Set the window dimensions (width, height) and center it on screen
        frame.setSize(500, 600);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        taskpanel.setLayout(new BorderLayout());


        //Create the TextField and Button
        taskInput = new JTextField(25);
        JButton addButton = new JButton("Add");
        inputpanel.add(taskInput);
        inputpanel.add(addButton);

        //Builds the task display area
        taskDisplay = new JTextArea();
        taskDisplay.setEditable(false);
        taskDisplay.setLineWrap(true);
        taskDisplay.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(taskDisplay);
        taskpanel.add(scrollPane, BorderLayout.CENTER);


        //Adds Action Listener to the button
        addButton.addActionListener(e -> {

            String input = taskInput.getText();
            if (!input.isBlank()) {
                tasks.add(new Task(input));
                fileManager.saveTasks(tasks);
            }
            displayTasks();
            taskInput.setText("");

        });

        //Sets up the Complete Textfield and button
        JPanel completePanel = new JPanel();
        completeInput = new JTextField(10);
        JButton completeButton = new JButton("Complete");
        completePanel.add(completeInput);
        completePanel.add(completeButton);
        completeButton.addActionListener(e -> {
            completeTask();
        });


        //Sets up the Remove Textfield and button (Had to adjust size to allow for both to look nice)

        removeInput = new JTextField(10);
        JButton removeButton = new JButton("Remove");
        completePanel.add(removeInput);
        completePanel.add(removeButton);
        removeButton.addActionListener(e -> {
            removeTask();
        });

        //Sets up the reset button (Pretty easy with the .clear method)
        JPanel resetPanel = new JPanel();
        JButton resetButton = new JButton("Reset");
        resetPanel.add(resetButton);
        resetButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to reset your task list?",
                    "Confirm Reset",
                    JOptionPane.YES_NO_OPTION
            );

            if(choice == JOptionPane.YES_OPTION){
                tasks.clear();
                fileManager.saveTasks(tasks);
                displayTasks();
            }
        });




        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(completePanel, BorderLayout.NORTH);
        bottomPanel.add(resetPanel, BorderLayout.SOUTH);
        frame.add(bottomPanel, BorderLayout.SOUTH);





        //Make the window visible
        displayTasks();
        frame.setVisible(true);
    }

    //Displays current to-do list
    public void displayTasks() {
        taskDisplay.setText("");
        if (!(tasks.isEmpty())) {

            taskDisplay.append("Your Tasks:\n ");
            for (int x = 0; x < tasks.size(); x++) {
                taskDisplay.append((x + 1) + ". " + tasks.get(x).getDescription());
                if (tasks.get(x).isCompleted()) {
                    taskDisplay.append(" [X]");
                    taskDisplay.append("\n");
                } else {
                    taskDisplay.append(" [ ]");
                    taskDisplay.append("\n");
                }
            }
        } else {
            taskDisplay.setText("No tasks currently available.");
        }

    }

    //Prompts the user to remove a task line, removes that task, and displays the edited list
    public void removeTask(){

        if (!(tasks.isEmpty())) {
            String input = removeInput.getText();
            int inputnum;
            try{
                inputnum = Integer.parseInt(input);
            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                return;
            }
            if(inputnum > 0 && inputnum <= tasks.size()){
                tasks.remove(inputnum - 1);
                fileManager.saveTasks(tasks);
                displayTasks();
                removeInput.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "Enter a number in range.");
                return;
            }


        } else {
            JOptionPane.showMessageDialog(null, "No tasks currently available.");
        }



    }

    //Displays the current task list, asks for a task to complete, when the user inputs the task, it checks it on the list
    public void completeTask() {
        if (!(tasks.isEmpty())) {

            String input = completeInput.getText();
            int inputnum;
            try{
                inputnum = Integer.parseInt(input);
            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                return;
            }
            if(inputnum > 0 && inputnum <= tasks.size()){
                tasks.get(inputnum - 1).setCompleted(true);
                fileManager.saveTasks(tasks);
                displayTasks();
                completeInput.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "Enter a number in range.");
                return;
            }


        } else {
            JOptionPane.showMessageDialog(null, "No tasks currently available.");
        }


    }
}
