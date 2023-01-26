package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TodoTest {

    private Todo todo1;
    private Todo todo2;
    private Task t1;
    private Task t2;
    private Task t3;

    @BeforeEach
    public void setUp() {
        todo1 = new Todo("Become a TA");
        todo2 = new Todo("Become a professor");
        t1 = new Task("Pass CPSC110 final", "04/04/2016", "DMP110");
        t2 = new Task("Apply to TA", "05/12/2016", "Home");
        t3 = new Task("Go to TA orientation", "08/14/2016", "ICICS/CS");
        todo1.addTask(t1);
        todo1.addTask(t2);
        todo1.addTask(t3);
    }

    @Test
    public void testConstructor() {
        assertEquals("Become a TA", todo1.getDescription());
        assertEquals("Become a professor", todo2.getDescription());
    }

    @Test
    public void testContains() {
        assertTrue(todo1.getSubTasks().contains(t1));
        assertTrue(todo1.getSubTasks().contains(t3));
        assertFalse(todo1.getSubTodos().contains(todo2));
        todo1.addTodo(todo2);
        assertTrue(todo1.getSubTodos().contains(todo2));
    }

    @Test
    public void testRemoveTask() {
        assertTrue(todo1.getSubTasks().contains(t1));
        todo1.removeTask(t1);
        assertFalse(todo1.getSubTasks().contains(t1));
    }

    @Test
    public void testRemoveTodo() {
        todo1.addTodo(todo2);
        assertTrue(todo1.getSubTodos().contains(todo2));
        todo1.removeTodo(todo2);
        assertFalse(todo1.getSubTodos().contains(todo2));
    }

    @Test
    public void testIsComplete() {
        assertFalse(todo1.isComplete());
        t1.complete();
        t2.complete();
        assertFalse(todo1.isComplete());
        t3.complete();
        assertTrue(todo1.isComplete());
        todo1.addTodo(todo2);
        assertTrue(todo1.isComplete());
    }
}