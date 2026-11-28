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
            if(input.isEmpty() || input.isBlank()){
                System.out.println("Error, try again");
            }
            else if(input.equals("Done")){
                break;
            }
            else{
                tasks.add(input);
            }
        }

        int taskcnt = 1;
        System.out.println("Your Tasks: ");
        for(int x = 0; x < tasks.size(); x++){
            System.out.println(taskcnt + ". " + tasks.get(x));
            taskcnt++;
        }

    }
}
