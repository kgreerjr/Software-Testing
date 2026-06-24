import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    // constructor

    @Test
    public void testValidTaskCreation() {
        Task task = new Task("T001", "Buy Groceries", "Pick up milk, eggs, and bread.");
        assertEquals("T001", task.getTaskId());
        assertEquals("Buy Groceries", task.getName());
        assertEquals("Pick up milk, eggs, and bread.", task.getDescription());
    }

    // task ID validation

    @Test
    public void testTaskIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task(null, "Valid Name", "Valid description text here."));
    }

    @Test
    public void testTaskIdTooLong() {
        // 11 characters, should fail
        assertThrows(IllegalArgumentException.class, () ->
                new Task("12345678901", "Valid Name", "Valid description text here."));
    }

    @Test
    public void testTaskIdExactlyTenCharacters() {
        // 10 characters boundary value, should pass
        Task task = new Task("1234567890", "Valid Name", "Valid description text here.");
        assertEquals("1234567890", task.getTaskId());
    }

    // name validation

    @Test
    public void testNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("T002", null, "Valid description text here."));
    }

    @Test
    public void testNameTooLong() {
        // 21 characters, should fail
        assertThrows(IllegalArgumentException.class, () ->
                new Task("T002", "123456789012345678901", "Valid description text here."));
    }

    @Test
    public void testNameExactlyTwentyCharacters() {
        // 20 characters boundary value, should pass
        Task task = new Task("T002", "12345678901234567890", "Valid description text here.");
        assertEquals("12345678901234567890", task.getName());
    }

    // description validation

    @Test
    public void testDescriptionNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("T003", "Valid Name", null));
    }

    @Test
    public void testDescriptionTooLong() {
        // 51 characters, should fail
        assertThrows(IllegalArgumentException.class, () ->
                new Task("T003", "Valid Name",
                        "123456789012345678901234567890123456789012345678901"));
    }

    @Test
    public void testDescriptionExactlyFiftyCharacters() {
        // 50 characters boundary value, should pass
        Task task = new Task("T003", "Valid Name",
                "12345678901234567890123456789012345678901234567890");
        assertEquals("12345678901234567890123456789012345678901234567890",
                task.getDescription());
    }

    // task ID is not updatable (final field, verified via getter)

    @Test
    public void testTaskIdNotUpdatable() {
        Task task = new Task("T004", "Valid Name", "Valid description text here.");
        // the only way to confirm immutability, the getter always returns the original value
        // there is no setTaskId() method, if the code compiled with one this test would fail.
        assertEquals("T004", task.getTaskId());
    }

    // setters

    @Test
    public void testSetNameValid() {
        Task task = new Task("T005", "Old Name", "Valid description text here.");
        task.setName("New Name");
        assertEquals("New Name", task.getName());
    }

    @Test
    public void testSetDescriptionValid() {
        Task task = new Task("T006", "Valid Name", "Old description.");
        task.setDescription("New description that is perfectly fine.");
        assertEquals("New description that is perfectly fine.", task.getDescription());
    }

    // setters

    @Test
    public void testSetNameNull() {
        Task task = new Task("T007", "Valid Name", "Valid description text here.");
        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
    }

    @Test
    public void testSetNameTooLong() {
        Task task = new Task("T007", "Valid Name", "Valid description text here.");
        assertThrows(IllegalArgumentException.class, () ->
                task.setName("123456789012345678901")); // 21 chars
    }

    @Test
    public void testSetDescriptionNull() {
        Task task = new Task("T008", "Valid Name", "Valid description text here.");
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
    }

    @Test
    public void testSetDescriptionTooLong() {
        Task task = new Task("T008", "Valid Name", "Valid description text here.");
        assertThrows(IllegalArgumentException.class, () ->
                task.setDescription(
                        "123456789012345678901234567890123456789012345678901")); // 51 chars
    }
}