import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentManagementSystem {
    private JFrame frame;
    private JTextField idField, nameField, ageField, courseField;
    private JButton addButton, viewButton, updateButton, deleteButton;
    private Connection conn;

    // Constructor
    public StudentManagementSystem() {
        connectDB();
        initUI();
    }

    // JDBC Connection
    private void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb", "root", "");
            System.out.println("✅ Connected to MySQL successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
        }
    }

    // Build Swing UI
    private void initUI() {
        frame = new JFrame("Student Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLayout(new GridLayout(6, 2, 10, 10));

        // Input fields
        frame.add(new JLabel("ID:"));
        idField = new JTextField();
        frame.add(idField);

        frame.add(new JLabel("Name:"));
        nameField = new JTextField();
        frame.add(nameField);

        frame.add(new JLabel("Age:"));
        ageField = new JTextField();
        frame.add(ageField);

        frame.add(new JLabel("Course:"));
        courseField = new JTextField();
        frame.add(courseField);

        // Buttons
        addButton = new JButton("Add");
        viewButton = new JButton("View");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        frame.add(addButton);
        frame.add(viewButton);
        frame.add(updateButton);
        frame.add(deleteButton);

        // Button Actions
        addButton.addActionListener(e -> addStudent());
        viewButton.addActionListener(e -> viewStudents());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        frame.setVisible(true);
    }

    // Add Student
    private void addStudent() {
        try {
            String sql = "INSERT INTO students (id, name, age, course) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(idField.getText()));
            pst.setString(2, nameField.getText());
            pst.setInt(3, Integer.parseInt(ageField.getText()));
            pst.setString(4, courseField.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(frame, "✅ Student added successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }

    // View Students
    private void viewStudents() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                  .append(" | Name: ").append(rs.getString("name"))
                  .append(" | Age: ").append(rs.getInt("age"))
                  .append(" | Course: ").append(rs.getString("course"))
                  .append("\n");
            }
            JOptionPane.showMessageDialog(frame, new JScrollPane(new JTextArea(sb.toString(), 10, 30)), "All Students", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }

    // Update Student
    private void updateStudent() {
        try {
            String sql = "UPDATE students SET name=?, age=?, course=? WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, nameField.getText());
            pst.setInt(2, Integer.parseInt(ageField.getText()));
            pst.setString(3, courseField.getText());
            pst.setInt(4, Integer.parseInt(idField.getText()));
            int rows = pst.executeUpdate();
            if (rows > 0)
                JOptionPane.showMessageDialog(frame, "✅ Student updated!");
            else
                JOptionPane.showMessageDialog(frame, "⚠️ ID not found!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }

    // Delete Student
    private void deleteStudent() {
        try {
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(idField.getText()));
            int rows = pst.executeUpdate();
            if (rows > 0)
                JOptionPane.showMessageDialog(frame, "🗑️ Student deleted!");
            else
                JOptionPane.showMessageDialog(frame, "⚠️ ID not found!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}



