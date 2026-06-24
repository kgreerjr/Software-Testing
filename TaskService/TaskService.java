import java.util.HashMap;
import java.util.Map;
 
public class TaskService {
 
    private final Map<String, Task> taskMap = new HashMap<>();
 
    // add a task, ID must be unique
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null.");
        }
        if (taskMap.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("A task with ID '" + task.getTaskId() + "' already exists.");
        }
        taskMap.put(task.getTaskId(), task);
    }
 
    // delete a task by task ID
    public void deleteTask(String taskId) {
        if (!taskMap.containsKey(taskId)) {
            throw new IllegalArgumentException("No task found with ID '" + taskId + "'.");
        }
        taskMap.remove(taskId);
    }
 
    // update name by task ID
    public void updateName(String taskId, String name) {
        Task task = getTaskById(taskId);
        task.setName(name);
    }
 
    // update description by task ID
    public void updateDescription(String taskId, String description) {
        Task task = getTaskById(taskId);
        task.setDescription(description);
    }
 
    // helper, look up task or throw
    public Task getTaskById(String taskId) {
        if (!taskMap.containsKey(taskId)) {
            throw new IllegalArgumentException("No task found with ID '" + taskId + "'.");
        }
        return taskMap.get(taskId);
    }
}