import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private JTextField taskField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JList<String> taskList;
    private DefaultListModel<String> listModel;

    public Main() {
        setTitle("To-Do List");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Модель списка
        listModel = new DefaultListModel<>();

        // Список
        taskList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Поле ввода
        taskField = new JTextField(20);

        // Кнопки
        addButton = new JButton("Добавить");
        deleteButton = new JButton("Удалить");
        clearButton = new JButton("Очистить");

        // Панель
        JPanel topPanel = new JPanel();
        topPanel.add(taskField);
        topPanel.add(addButton);
        topPanel.add(deleteButton);
        topPanel.add(clearButton);

        // Размещение
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // 🔹 Добавление задачи
        addButton.addActionListener(e -> addTask());

        // 🔹 Удаление задачи
        deleteButton.addActionListener(e -> deleteTask());

        // 🔹 Очистка списка
        clearButton.addActionListener(e -> listModel.clear());

        // 🔹 Добавление по Enter
        taskField.addActionListener(e -> addTask());
    }

    private void addTask() {
        String task = taskField.getText().trim();

        if (!task.isEmpty()) {
            listModel.addElement(task);
            taskField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Введите задачу!");
        }
    }

    private void deleteTask() {
        int selectedIndex = taskList.getSelectedIndex();

        if (selectedIndex != -1) {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Удалить задачу?",
                    "Подтверждение",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                listModel.remove(selectedIndex);
            }

        } else {
            JOptionPane.showMessageDialog(this, "Выберите задачу!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}