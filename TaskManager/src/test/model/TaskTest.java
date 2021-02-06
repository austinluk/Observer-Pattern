package model;

import model.Task;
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
    public void testGetters() {
        assertEquals(task.getDate(), "08/16/2017");
        assertEquals(task.getLocation(), "JJ Bean");
        assertEquals(task.getDescription(), "Get a coffee on 08/16/2017 @JJ Bean");
    }

    @Test
    public void testSetters() {
        assertEquals(task.getDate(), "08/16/2017");
        task.setDate("09/16/2017");
        assertEquals(task.getDate(), "09/16/2017");
        assertEquals(task.getLocation(), "JJ Bean");
        task.setLocation("Starbucks");
        assertEquals(task.getLocation(), "Starbucks");
    }

    @Test
    public void testcomplete() {
        assertFalse(task.getStatus());
        task.complete();
        assertTrue(task.getStatus());
    }


}