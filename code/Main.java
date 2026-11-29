import javax.swing.*;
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

}



