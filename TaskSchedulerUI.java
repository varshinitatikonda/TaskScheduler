import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class TaskSchedulerUI {
    private JFrame frame;
    private TaskManager taskManager;
    private DefaultListModel<String> listModel;
    private JList<String> taskList;

    public TaskSchedulerUI() {
        taskManager = new TaskManager();
        taskManager.loadTasks();
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Task Scheduler");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        
        // Task List
        listModel = new DefaultListModel<>();
        refreshTaskList();
        taskList = new JList<>(listModel);
        panel.add(new JScrollPane(taskList), BorderLayout.CENTER);

        // Control Buttons
        JPanel buttonPanel = new JPanel();
        
        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(e -> showAddTaskDialog());
        
        JButton deleteButton = new JButton("Delete Task");
        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                taskManager.deleteTask(selectedIndex);
                refreshTaskList();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }

    private void showAddTaskDialog() {
        JTextField titleField = new JTextField();
        JTextField descField = new JTextField();
        JTextField dateField = new JTextField(LocalDate.now().toString());

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(descField);
        panel.add(new JLabel("Due Date (YYYY-MM-DD):"));
        panel.add(dateField);

        int result = JOptionPane.showConfirmDialog(
            frame, panel, "Add New Task",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                Task task = new Task(
                    titleField.getText(),
                    descField.getText(),
                    LocalDate.parse(dateField.getText())
                );
                taskManager.addTask(task);
                refreshTaskList();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Invalid date format!");
            }
        }
    }

    private void refreshTaskList() {
        listModel.clear();
        for (Task task : taskManager.getAllTasks()) {
            listModel.addElement(task.toString());
        }
    }
}
