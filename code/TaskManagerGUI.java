import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class TaskManagerGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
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
            JTextField taskInput = new JTextField(25);
            JButton addButton = new JButton("Add");
            inputpanel.add(taskInput);
            inputpanel.add(addButton);

            //Builds the task display area
            JTextArea taskDisplay = new JTextArea();
            taskDisplay.setEditable(false);
            taskDisplay.setLineWrap(true);
            taskDisplay.setWrapStyleWord(true);
            JScrollPane scrollPane = new JScrollPane(taskDisplay);
            taskpanel.add(scrollPane, BorderLayout.CENTER);

            
            //Adds Action Listener to the button
            addButton.addActionListener(e -> {

                String input = taskInput.getText();
                if(!input.isBlank()) {
                    System.out.println(input);
                }
            });

            //Make the window visible (always do this last)
            frame.setVisible(true);
        });
    }
}
