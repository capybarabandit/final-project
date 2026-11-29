# To-Do List Project

A helpful program to organize every-day tasks!

The Problem: I can sometimes struggle with procrastination and actually getting my work done, so I find it helpful to write out a list of everything that I need to do in a given day. However, It can be difficult to categorize everything at once and writing everything down can also be a hassle. This project aims to solve this issue by allowing me to use a program to easily add items to a list saved on my device, as well as check off any items that I actually finish.

How it works: The main way that the program categorizes the tasks is through a custom Task object that stores a String description of the task and it's completion status as a boolean. When the program is ran, it creates an ArrayList to hold Task objects. It then creates a TaskFileManager object, which is designed to save and load tasks created during previous uses of the program. This TaskFileManager object loads a list of tasks from a text file and formats them into Task objects, before placing them in the ArrayList. Then, the GUI is initialized. The GUI is a small menu that opens up when the code is ran. Within this GUI are 4 main elements: A section to add tasks, a section to complete tasks, a section to remove tasks, and a large text display of all current tasks and their completion status. To add a task, simply type out your task and click the add button. This will add your task to the numbered list and save it to the text document. To remove or complete a task, place the number of the task into the corresponding text box and his the corresponding button. Both removing and completing tasks will also save the list to the text document. When you are finished, simply close the window. This will stop the running code. Next time you run the program, your changes will have been saved and your task list will remain. <img width="420" height="260" alt="flowchart" src="https://github.com/user-attachments/assets/01cb31bd-73a1-49a5-8dc8-8d1dc68e87ba" />

Tech Stack: The language I used for this project is Java. The main libraries I imported from were java.util, java.swing, java.io, and java.awt.

Repo-Cloning: 
  1. Insure you have GIT and Java JDK 11 or newer installed
  2. Open your terminal and type "git clone YOUR_GITHUB_REPOSITORY_URL" (remove the " ")
  3. Navigate to your project download folder using cd
  4. Insure all the .java files are in the project root folder
  5. Compile all the files using "javac *.java"
  6. Run Main.java using "java Main"
  7. The window should run, a .txt file called Tasks.txt should also be created in the root folder.

Completion List:
  Created a GUI that displays a task list - [X]
  Added the ability to add and remove items - [X]
  Added the ability to mark items as complete - [X]
  Added automatic saving and loading to the item lists - [X]
  Added button to reset list - [ ]
  Added option to add sub-tasks - [ ]

Video Walkthrough: __________
  

