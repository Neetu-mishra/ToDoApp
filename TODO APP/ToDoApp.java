import javax.swing.*;
import java.awt.*;  
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ToDoApp extends JFrame {

    private DefaultListModel<String> listModel;   // Holds tasks
    private JList<String> taskList;               // Displays tasks
    private JTextField taskField;                 // Input box for tasks

    public ToDoApp() {
        // Window title
        setTitle("To-Do App");

        // Close when user clicks X
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set window size
        setSize(400, 400);

        // Layout
        setLayout(new BorderLayout());

        // Task list (center)
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(taskList);
        add(scrollPane, BorderLayout.CENTER);

        // Input field + buttons (bottom panel)
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        taskField = new JTextField(15);
        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");

        panel.add(taskField);
        panel.add(addButton);
        panel.add(deleteButton);

        add(panel, BorderLayout.SOUTH);

        // Add button action
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String task = taskField.getText().trim();
                if (!task.isEmpty()) {
                    listModel.addElement(task);
                    taskField.setText(""); // clear after adding
                }
            }
        });

        //  Delete button action
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = taskList.getSelectedIndex();
                if (selectedIndex != -1) {
                    listModel.remove(selectedIndex);
                }
            }
        });

        // Show window
        setVisible(true);
    }

    public static void main(String[] args) {
        new ToDoApp();
    }
} 
