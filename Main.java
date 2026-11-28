import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        String input;
        while(true){
            System.out.println("Enter a new task: ");
            input = scanner.nextLine();
            if(input.equals("Done")){
                break;
            }
            tasks.add(input);
        }

    }
}
