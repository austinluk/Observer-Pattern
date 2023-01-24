package model;

public class Task {

    private String description;
    private String date;
    private String location;
    private boolean complete;

    public Task(String description, String date, String location) {
        this.description = description;
        this.date = date;
        this.location = location;
        complete = false;
    }

    // getters
    public String getDate() {
        return date;
    }

    // setters
    public void setDate(String date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isComplete() {
        return complete;
    }

    public String getDescription() {
        return description + " on " + getDate() + " @" + getLocation();
    }

    public void complete() {
        complete = true;
    }

    public void display() {
        display(" ");
    }

    public void display(String indentSpace) {
        System.out.println(indentSpace + this.getDescription());
    }
}