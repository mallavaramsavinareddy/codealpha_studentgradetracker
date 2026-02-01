
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTrackerGUI extends JFrame {

    ArrayList<Student> students = new ArrayList<>();
    JTextArea displayArea;
    JTextField nameField, gradeField;

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        nameField = new JTextField(10);
        gradeField = new JTextField(5);
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Grade:"));
        inputPanel.add(gradeField);
        inputPanel.add(addButton);
        inputPanel.add(reportButton);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            int grade = Integer.parseInt(gradeField.getText());
            students.add(new Student(name, grade));
            nameField.setText("");
            gradeField.setText("");
        });

        reportButton.addActionListener(e -> showReport());

        setVisible(true);
    }

    void showReport() {
        int total = 0;
        int highest = students.get(0).grade;
        int lowest = students.get(0).grade;

        displayArea.setText("Name\tGrade\n");

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) highest = s.grade;
            if (s.grade < lowest) lowest = s.grade;
            displayArea.append(s.name + "\t" + s.grade + "\n");
        }

        double avg = (double) total / students.size();
        displayArea.append("\nAverage: " + avg);
        displayArea.append("\nHighest: " + highest);
        displayArea.append("\nLowest : " + lowest);
    }

    public static void main(String[] args) {
        new StudentGradeTrackerGUI();
    }
}
