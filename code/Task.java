public class Task {
    private String description;
    private boolean completed;


    //Constructor for description, completion defaults to false
    public Task(String description){
        this.description = description;
        completed = false;
    }

    //Returns description
    public String getDescription(){
        return description;
    }
    
    //Returns completion status
    public boolean isCompleted(){
        return completed;
    }

    //Sets new description
    public void setDescription(String description){
        this.description = description;
    }

    //Sets completion status
    public void setCompleted(boolean completed){
        this.completed = completed;
    }
}
