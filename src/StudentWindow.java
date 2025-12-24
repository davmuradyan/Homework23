import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

public class StudentWindow extends JFrame implements ActionListener
{
    UniversityDAO universityDAO = new UniversityDAO();

    JTable table;
    DefaultTableModel tableModel;
    JButton addButton = new JButton("Add Student");
    JButton deleteButton = new JButton("Delete Student");
    JButton filterButton = new JButton("Filter Students");
    JButton showAllButton = new JButton("Show All Students");

    JTextField nameField = new JTextField(10);
    JTextField surnameField = new JTextField(10);
    JTextField birthdayField = new JTextField(10);

    public StudentWindow() {
        setTitle("University");
        setLayout(new BorderLayout());
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create table
        String[] columnNames = {"ID", "Name", "Surname", "Birthday",
                "Age"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Create input panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Surname:"));
        inputPanel.add(surnameField);
        inputPanel.add(new JLabel("Birthday (YYYY-MM-DD):"));
        inputPanel.add(birthdayField);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(filterButton);
        buttonPanel.add(showAllButton);

        // Add action listeners
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        filterButton.addActionListener(this);
        showAllButton.addActionListener(this);

        // Add components to frame
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load initial data
        loadStudents();

        setVisible(true);
    }

    private void loadStudents() {
        tableModel.setRowCount(0);
        List<Student> students = universityDAO.getAllStudents();
        for (Student student : students) {
            Object[] row = {
                    student.getId(),
                    student.getName(),
                    student.getSurname(),
                    student.getBirthday(),
                    student.getAge()
            };
            tableModel.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            try {
                String name = nameField.getText();
                String surname = surnameField.getText();
                LocalDate birthday =
                        LocalDate.parse(birthdayField.getText());

                Student student = new Student(0, name, surname,
                        birthday);
                // Add to database
                universityDAO.addStudent(student);

                // Remove all rows from table
                tableModel.setRowCount(0);

                // Load students again
                loadStudents();
                clearFields();
                JOptionPane.showMessageDialog(this, "Student added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " +
                        ex.getMessage());
            }
        } else if (e.getSource() == deleteButton) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to delete this student?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    // Delete from database
                    universityDAO.deleteStudent(id);

                    // Remove all rows from table
                    tableModel.setRowCount(0);

                    // Load students again
                    loadStudents();
                    JOptionPane.showMessageDialog(this, "Student deleted successfully!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a student to delete!");
            }
        } else if (e.getSource() == filterButton) {
            // Remove all rows from table
            tableModel.setRowCount(0);

            // Load filtered students
            List<Student> filteredStudents = universityDAO.Filter();
            for (Student student : filteredStudents) {
                Object[] row = {
                        student.getId(),
                        student.getName(),
                        student.getSurname(),
                        student.getBirthday(),
                        student.getAge()
                };
                tableModel.addRow(row);
            }
        } else if (e.getSource() == showAllButton) {
            // Remove all rows from table
            tableModel.setRowCount(0);

            // Load all students
            loadStudents();
        }
    }

    private void clearFields() {
        nameField.setText("");
        surnameField.setText("");
        birthdayField.setText("");
    }
} 