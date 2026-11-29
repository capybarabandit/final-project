import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;




public class TaskManagerGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 1. Create the frame with a window title
            JFrame frame = new JFrame("My To-Do List");

            // 2. Exit the program when the user closes the window
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 3. Create a panel and add components to it
            JPanel panel = new JPanel();
            JLabel label = new JLabel("Hello, Swing!");
            panel.add(label);

            // 4. Add the panel to the frame
            frame.add(panel);

            // 5. Set the window dimensions (width, height) and center it on screen
            frame.setSize(500, 600);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            // 6. Make the window visible (always do this last)
            frame.setVisible(true);
        });
    }
}
