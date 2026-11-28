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
            else if(input.equalsIgnoreCase("Done")){
                break;
            }
            else{
                tasks.add(input);
            }
        }


        System.out.println("Your Tasks: ");
        for(int x = 0; x < tasks.size(); x++){
            System.out.println((x+1) + ". " + tasks.get(x));

        }
        if(!(tasks.isEmpty())) {
            System.out.println("Enter the number of tasks you want to remove:");
            int num = 0;
            while (true) {
                if(!scanner.hasNextInt()){
                    System.out.println("Error, Please enter a number.");
                    scanner.next();
                    continue;
                }
                else{
                    num = scanner.nextInt();
                }

                if (num > tasks.size() || num <= 0) {
                    System.out.println("Invalid task number.");
                    continue;
                }
                else{
                    break;
                }


            }

            while ((num > tasks.size()) || num <= 0) {
                System.out.println("Error, try again");
                num = scanner.nextInt();
            }
            tasks.remove(num - 1);
            }

            System.out.println("Your Tasks: ");
            for (int x = 0; x < tasks.size(); x++) {
                System.out.println((x + 1) + ". " + tasks.get(x));

            }
        }

    }


