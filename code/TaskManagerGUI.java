import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;




public class TaskManagerGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            //Create the frame with a window title
            JFrame frame = new JFrame("My To-Do List");

            //Exit the program when the user closes the window
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            //Create a panel and add components to it
            JPanel panel = new JPanel();
            JLabel label = new JLabel("Add a new Task:");
            panel.add(label);

            //Add the panel to the frame
            frame.add(panel, BorderLayout.NORTH);

            //Set the window dimensions (width, height) and center it on screen
            frame.setSize(500, 600);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            

            //Create the TextField and Button
            JTextField taskInput = new JTextField(25);
            JButton addButton = new JButton("Add");
            panel.add(taskInput);
            panel.add(addButton);

            //Make the window visible (always do this last)
            frame.setVisible(true);
        });
    }
}
