package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class TaskTest {

    private Task task;

    @BeforeEach
    public void setUp() {
        task = new Task("Get a coffee", "08/16/2017", "JJ Bean");
    }

    @Test
    public void testSetters() {
        assertEquals("08/16/2017", task.getDate());
        task.setDate("09/16/2017");
        assertEquals("09/16/2017", task.getDate());
        assertEquals("JJ Bean", task.getLocation());
        task.setLocation("Starbucks");
        assertEquals("Starbucks", task.getLocation());
    }

    @Test
    public void testComplete() {
        assertFalse(task.isComplete());
        task.complete();
        assertTrue(task.isComplete());
    }


}