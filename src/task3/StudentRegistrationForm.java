package task3;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Student {
    String name;
    String rollNo;
    String department;
    String gender;

    Student(String name, String rollNo, String department, String gender) {
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
        this.gender = gender;
    }
}

public class StudentRegistrationForm extends JFrame implements ActionListener {
    JTextField nameField = new JTextField();
    JTextField rollField = new JTextField();
    JComboBox<String> departmentBox = new JComboBox<>(new String[] { "CS", "SE", "IT" });
    JRadioButton maleButton = new JRadioButton("Male", true);
    JRadioButton femaleButton = new JRadioButton("Female");
    JCheckBox termsBox = new JCheckBox("I agree to the terms");
    JButton submitButton = new JButton("Submit");
    JButton clearButton = new JButton("Clear");
    JTextArea detailsArea = new JTextArea(6, 20);

    public StudentRegistrationForm() {
        setTitle("Student Registration");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        ButtonGroup group = new ButtonGroup();
        group.add(maleButton);
        group.add(femaleButton);

        JPanel genderPanel = new JPanel();
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);

        JPanel panel = new JPanel(new GridLayout(6, 2));
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Roll No:"));
        panel.add(rollField);
        panel.add(new JLabel("Department:"));
        panel.add(departmentBox);
        panel.add(new JLabel("Gender:"));
        panel.add(genderPanel);
        panel.add(termsBox);
        panel.add(new JLabel());
        panel.add(submitButton);
        panel.add(clearButton);

        add(panel, BorderLayout.CENTER);
        add(detailsArea, BorderLayout.SOUTH);

        submitButton.addActionListener(this);
        clearButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText().trim();
            String rollNo = rollField.getText().trim();

            if (name.isEmpty() || rollNo.isEmpty() || !termsBox.isSelected()) {
                JOptionPane.showMessageDialog(this, "Enter name, roll no and agree to the terms",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String gender = "Male";
            if (femaleButton.isSelected()) {
                gender = "Female";
            }

            String department = (String) departmentBox.getSelectedItem();
            Student s = new Student(name, rollNo, department, gender);

            detailsArea.setText("Name: " + s.name + "\nRoll No: " + s.rollNo
                    + "\nDepartment: " + s.department + "\nGender: " + s.gender
                    + "\nTerms: Agreed");
        } else {
            nameField.setText("");
            rollField.setText("");
            departmentBox.setSelectedIndex(0);
            maleButton.setSelected(true);
            termsBox.setSelected(false);
            detailsArea.setText("");
        }
    }

    public static void main(String[] args) {
        StudentRegistrationForm form = new StudentRegistrationForm();
        form.setVisible(true);
    }
}
