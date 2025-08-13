import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class ToDoApp extends JFrame {
    private static final Font APP_FONT = new Font("Segoe UI", Font.PLAIN, 16);
    private final JPanel tasksPanel;
    private final JTextField taskField;
    private final List<Task> tasks;

    public ToDoApp() {
        setTitle("To-Do List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 600);
        setLocationRelativeTo(null); // Center window
        setLayout(new BorderLayout());

    tasks = new ArrayList<>();

        // Set global font for all UI
        setUIFont(APP_FONT);

        // Main panel for tasks and input
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title label
        JLabel titleLabel = new JLabel("My To-Do List");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Tasks panel
        tasksPanel = new JPanel();
        tasksPanel.setLayout(new BoxLayout(tasksPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(tasksPanel);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        taskField = new JTextField();
        taskField.setFont(APP_FONT);
        JButton addButton = new JButton("Add Task");
        addButton.setToolTipText("Add a new task");
        addButton.setFont(APP_FONT.deriveFont(Font.BOLD));
        addButton.setBackground(new Color(0, 120, 215));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);
        mainPanel.add(inputPanel, BorderLayout.SOUTH);

        // Add task on button click or Enter key
        addButton.addActionListener(e -> addTask());
        taskField.addActionListener(e -> addTask());

        add(mainPanel);
    }

    private void addTask() {
        String text = taskField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Task cannot be empty.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        tasks.add(new Task(text));
        taskField.setText("");
        refreshTasks();
    }

    private void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            refreshTasks();
        }
    }

    private void editTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            Task task = tasks.get(index);
            String newText = JOptionPane.showInputDialog(this, "Edit Task:", task.text);
            if (newText != null) {
                newText = newText.trim();
                if (!newText.isEmpty()) {
                    task.text = newText;
                    refreshTasks();
                }
            }
        }
    }

    private void toggleComplete(int index) {
        if (index >= 0 && index < tasks.size()) {
            Task task = tasks.get(index);
            task.completed = !task.completed;
            refreshTasks();
        }
    }

    private void refreshTasks() {
        tasksPanel.removeAll();
        final int TASK_HEIGHT = 48;
        for (int i = 0; i < tasks.size(); i++) {
            final int idx = i;
            Task task = tasks.get(idx);
            JPanel taskItem = new JPanel(new BorderLayout(5, 5));
            taskItem.setBackground(Color.WHITE);
            taskItem.setAlignmentX(Component.LEFT_ALIGNMENT);
            taskItem.setMaximumSize(new Dimension(Integer.MAX_VALUE, TASK_HEIGHT));
            taskItem.setPreferredSize(new Dimension(0, TASK_HEIGHT));
            taskItem.setMinimumSize(new Dimension(0, TASK_HEIGHT));

            // Complete checkbox
            JCheckBox completeBox = new JCheckBox();
            completeBox.setSelected(task.completed);
            completeBox.addActionListener(e -> toggleComplete(idx));
            taskItem.add(completeBox, BorderLayout.WEST);

            // Task label (with strikethrough if completed)
            JLabel taskLabel = new JLabel(task.text);
            taskLabel.setFont(APP_FONT);
            if (task.completed) {
                taskLabel.setForeground(Color.GRAY);
                taskLabel.setText("<html><strike>" + task.text + "</strike></html>");
            }

            // Edit button
            JButton editButton = new JButton("Edit");
            editButton.setToolTipText("Edit this task");
            editButton.setFont(APP_FONT.deriveFont(Font.BOLD));
            editButton.setBackground(new Color(255, 193, 7));
            editButton.setForeground(Color.DARK_GRAY);
            editButton.setFocusPainted(false);
            editButton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
            editButton.addActionListener(e -> editTask(idx));

            // Delete button
            JButton deleteButton = new JButton("Delete");
            deleteButton.setToolTipText("Delete this task");
            deleteButton.setFont(APP_FONT.deriveFont(Font.BOLD));
            deleteButton.setBackground(new Color(220, 53, 69));
            deleteButton.setForeground(Color.WHITE);
            deleteButton.setFocusPainted(false);
            deleteButton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
            deleteButton.addActionListener(e -> deleteTask(idx));

            JPanel rightPanel = new JPanel();
            rightPanel.setOpaque(false);
            rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.X_AXIS));
            rightPanel.add(editButton);
            rightPanel.add(Box.createHorizontalStrut(5));
            rightPanel.add(deleteButton);

            taskItem.add(taskLabel, BorderLayout.CENTER);
            taskItem.add(rightPanel, BorderLayout.EAST);
            taskItem.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

            // Add vertical spacing and add to panel
            tasksPanel.add(Box.createVerticalStrut(5));
            tasksPanel.add(taskItem);
        }
        tasksPanel.revalidate();
        tasksPanel.repaint();
    }
    // Task model
    private static class Task {
        String text;
        boolean completed;
        Task(String text) {
            this.text = text;
            this.completed = false;
        }
    }

    // Set global font for all UI components
    private static void setUIFont(Font font) {
        java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = UIManager.get(key);
            if (value instanceof javax.swing.plaf.FontUIResource) {
                UIManager.put(key, font);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ToDoApp app = new ToDoApp();
            app.setVisible(true);
        });
    }
}
