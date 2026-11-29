import java.util.ArrayList;
import java.io.*;


public class TaskFileManager {

    /*Creates tasks.txt if it doesn't exist already, then pulls the tasks from tasks.txt and saves them in the tasks
    array list created in Main.java*/
    public void loadTasks(ArrayList<Task> tasks) {
        File file = new File("tasks.txt");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

        } catch (IOException e) {
            System.out.println("Error creating tasks file.");
            return;
        }
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;

            while ((line = reader.readLine()) != null) {
                int separatorIndex = line.lastIndexOf("|");

                if (separatorIndex != -1) {
                    String description = line.substring(0, separatorIndex);
                    String completionStatus = line.substring(separatorIndex + 1);

                    if (!description.isBlank()
                            && (completionStatus.equalsIgnoreCase("true")
                            || completionStatus.equalsIgnoreCase("false"))) {

                        boolean completed = Boolean.parseBoolean(completionStatus);
                        Task newTask = new Task(description);
                        newTask.setCompleted(completed);
                        tasks.add(newTask);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    //Saves tasks to tasks.txt, uses printwriter to print onto the file
    public void saveTasks(ArrayList<Task> tasks){
        try (PrintWriter writer = new PrintWriter(new FileWriter("tasks.txt"))) {

            for(int x = 0; x < tasks.size();x++){
                writer.println(tasks.get(x).getDescription() + "|" + tasks.get(x).isCompleted());
            }
            if (writer.checkError()) {
                System.out.println("Error writing tasks to file.");
            }

        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }






}
