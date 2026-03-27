import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private static final String FILE_PATH = "tasks.json";

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public void deleteTask(int index) {
        tasks.remove(index);
        saveTasks();
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    private void saveTasks() {
        JSONArray jsonArray = new JSONArray();
        for (Task task : tasks) {
            JSONObject jsonTask = new JSONObject();
            jsonTask.put("title", task.getTitle());
            jsonTask.put("description", task.getDescription());
            jsonTask.put("dueDate", task.getDueDate().toString());
            jsonTask.put("isCompleted", task.isCompleted());
            jsonArray.put(jsonTask);
        }

        try (FileWriter file = new FileWriter(FILE_PATH)) {
            file.write(jsonArray.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadTasks() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            JSONArray jsonArray = new JSONArray(content.toString());
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonTask = jsonArray.getJSONObject(i);
                Task task = new Task(
                    jsonTask.getString("title"),
                    jsonTask.getString("description"),
                    LocalDate.parse(jsonTask.getString("dueDate"))
                );
                task.setCompleted(jsonTask.getBoolean("isCompleted"));
                tasks.add(task);
            }
        } catch (Exception e) {
            // File doesn't exist on first run
        }
    }
}
