import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    private TaskService service;

    @BeforeEach
    public void setUp() {
        service = new TaskService();
    }

    // addTask

    @Test
    public void testAddTaskSuccess() {
        Task task = new Task("T001", "Buy Groceries", "Pick up milk, eggs, and bread.");
        service.addTask(task);
        assertEquals("Buy Groceries", service.getTaskById("T001").getName());
    }

    @Test
    public void testAddTaskDuplicateIdThrows() {
        Task task1 = new Task("T001", "Buy Groceries", "Pick up milk, eggs, and bread.");
        Task task2 = new Task("T001", "Do Laundry", "Wash and dry clothes.");
        service.addTask(task1);
        assertThrows(IllegalArgumentException.class, () -> service.addTask(task2));
    }

    @Test
    public void testAddNullTaskThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    @Test
    public void testAddMultipleUniqueTasksSuccess() {
        service.addTask(new Task("T001", "Task One", "First task description here."));
        service.addTask(new Task("T002", "Task Two", "Second task description here."));
        service.addTask(new Task("T003", "Task Three", "Third task description here."));
        assertEquals("Task One",   service.getTaskById("T001").getName());
        assertEquals("Task Two",   service.getTaskById("T002").getName());
        assertEquals("Task Three", service.getTaskById("T003").getName());
    }

    // deleteTask

    @Test
    public void testDeleteTaskSuccess() {
        service.addTask(new Task("T001", "Buy Groceries", "Pick up milk, eggs, and bread."));
        service.deleteTask("T001");
        assertThrows(IllegalArgumentException.class, () -> service.getTaskById("T001"));
    }

    @Test
    public void testDeleteNonExistentTaskThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("GHOST"));
    }

    @Test
    public void testDeleteOneOfManyTasks() {
        service.addTask(new Task("T001", "Task One", "First task description here."));
        service.addTask(new Task("T002", "Task Two", "Second task description here."));
        service.deleteTask("T001");
        // T001 is gone, T002 still exists
        assertThrows(IllegalArgumentException.class, () -> service.getTaskById("T001"));
        assertEquals("Task Two", service.getTaskById("T002").getName());
    }

    // updateName

    @Test
    public void testUpdateNameSuccess() {
        service.addTask(new Task("T001", "Old Name", "Valid description text here."));
        service.updateName("T001", "New Name");
        assertEquals("New Name", service.getTaskById("T001").getName());
    }

    @Test
    public void testUpdateNameNonExistentTaskThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                service.updateName("GHOST", "New Name"));
    }

    @Test
    public void testUpdateNameNullThrows() {
        service.addTask(new Task("T001", "Old Name", "Valid description text here."));
        assertThrows(IllegalArgumentException.class, () ->
                service.updateName("T001", null));
    }

    @Test
    public void testUpdateNameTooLongThrows() {
        service.addTask(new Task("T001", "Old Name", "Valid description text here."));
        assertThrows(IllegalArgumentException.class, () ->
                service.updateName("T001", "123456789012345678901")); // 21 chars
    }

    @Test
    public void testUpdateNameBoundaryTwentyChars() {
        service.addTask(new Task("T001", "Old Name", "Valid description text here."));
        service.updateName("T001", "12345678901234567890"); // exactly 20
        assertEquals("12345678901234567890", service.getTaskById("T001").getName());
    }

    // updateDescription

    @Test
    public void testUpdateDescriptionSuccess() {
        service.addTask(new Task("T001", "Valid Name", "Old description."));
        service.updateDescription("T001", "Brand new description that fits fine.");
        assertEquals("Brand new description that fits fine.",
                service.getTaskById("T001").getDescription());
    }

    @Test
    public void testUpdateDescriptionNonExistentTaskThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                service.updateDescription("GHOST", "Some description."));
    }

    @Test
    public void testUpdateDescriptionNullThrows() {
        service.addTask(new Task("T001", "Valid Name", "Old description."));
        assertThrows(IllegalArgumentException.class, () ->
                service.updateDescription("T001", null));
    }

    @Test
    public void testUpdateDescriptionTooLongThrows() {
        service.addTask(new Task("T001", "Valid Name", "Old description."));
        assertThrows(IllegalArgumentException.class, () ->
                service.updateDescription("T001",
                        "123456789012345678901234567890123456789012345678901")); // 51 chars
    }

    @Test
    public void testUpdateDescriptionBoundaryFiftyChars() {
        service.addTask(new Task("T001", "Valid Name", "Old description."));
        service.updateDescription("T001",
                "12345678901234567890123456789012345678901234567890"); // exactly 50
        assertEquals("12345678901234567890123456789012345678901234567890",
                service.getTaskById("T001").getDescription());
    }

    // Task ID is not updatable (no updateTaskId method exists)

    @Test
    public void testTaskIdRemainsUnchangedAfterUpdates() {
        service.addTask(new Task("T001", "Valid Name", "Valid description text here."));
        service.updateName("T001", "Updated Name");
        service.updateDescription("T001", "Updated description that is fine.");
        // ID must remain the same
        assertEquals("T001", service.getTaskById("T001").getTaskId());
    }
}