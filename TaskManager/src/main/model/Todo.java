package model;

import java.util.LinkedList;
import java.util.List;


public class Todo {

    private String description;
    private List<Todo> subTodos;
    private List<Task> subTasks;

    public Todo(String description) {
        this.description = description;
        subTodos = new LinkedList<>();
        subTasks = new LinkedList<>();
    }

    // getters
    public String getDescription() {
        return description;
    }

    public List<Todo> getSubTodos() {
        return subTodos;
    }

    public List<Task> getSubTasks() {
        return subTasks;
    }

    /**
     * Adds a to-do to this to-do, if it's not already added
     *
     * @param td the item we want to add to this to-do
     * @return true if item is successfully added, else false
     */
    public boolean addTodo(Todo td) {
        if (!subTodos.contains(td)) {
            subTodos.add(td);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Removes to-do from this to-do
     *
     * @param td the item we want to remove
     * @return true if td was previously contained in this to-do, else false
     */
    public boolean removeTodo(Todo td) {
        if (subTodos.contains(td)) {
            subTodos.remove(td);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Adds a task to this to-do, if it's not already added
     *
     * @param t the task we want to add to our subtasks
     * @return true if task is successfully added, else false
     */
    public boolean addTask(Task t) {
        if (!subTasks.contains(t)) {
            subTasks.add(t);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Removes task from this to-do
     *
     * @param t the task we want to remove
     * @return true if t was previously contained in this to-do, else false
     */
    public boolean removeTask(Task t) {
        if (subTasks.contains(t)) {
            subTasks.remove(t);
            return true;
        } else {
            return false;
        }
    }

    public boolean isComplete() {
        return subTodosComplete() && subTasksComplete();
    }

    public void display() {
        display(" ");
    }

    public void display(String indentSpace) {
        System.out.println(indentSpace + getDescription());
        for (Todo todo : subTodos) {
            todo.display(indentSpace + indentSpace);
        }

        for (Task task : subTasks) {
            task.display(indentSpace + indentSpace);
        }
    }

    /**
     * @return true if subtodos are complete
     */
    private boolean subTodosComplete() {
        boolean allTodosComplete = true;
        for (Todo td : subTodos) {
            if (!td.isComplete()) {
                allTodosComplete = false;
            }
        }
        return allTodosComplete;
    }

    /**
     * @return true if subtasks are complete
     */
    private boolean subTasksComplete() {
        boolean allSubTasksComplete = true;
        for (Task t : subTasks) {
            if (!t.isComplete()) {
                allSubTasksComplete = false;
            }
        }
        return allSubTasksComplete;
    }
}