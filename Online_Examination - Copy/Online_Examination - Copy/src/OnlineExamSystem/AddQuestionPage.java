package OnlineExamSystem;

import javax.swing.*;
import java.sql.*;
import java.awt.*;

public class AddQuestionPage extends JFrame {

    JTextField questionField, op1Field, op2Field, op3Field, op4Field;
    JComboBox<String> correctBox, subjectBox;
    JButton saveBtn, clearBtn, backBtn;

    public AddQuestionPage(String adminName) {

        setTitle("Add Question");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 245, 255));

        // ===== TITLE =====
        JLabel title = new JLabel("Add Question (Admin: " + adminName + ")");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(180, 20, 400, 30);
        add(title);

        // ===== SUBJECT =====
        JLabel lblSubject = new JLabel("Subject:");
        lblSubject.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSubject.setBounds(120, 80, 100, 30);
        add(lblSubject);

        subjectBox = new JComboBox<>();
        subjectBox.setBounds(230, 80, 350, 30);
        subjectBox.setEditable(true);
        add(subjectBox);

        loadSubjects(); // 🔥 load existing subjects

        // ===== LABELS =====
        String[] labels = {"Question:", "Option 1:", "Option 2:", "Option 3:", "Option 4:", "Correct:"};
        int y = 130;

        for (String text : labels) {
            JLabel lbl = new JLabel(text);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
            lbl.setBounds(120, y, 100, 25);
            add(lbl);
            y += 40;
        }

        // ===== FIELDS =====
        questionField = createField(230, 130);
        op1Field = createField(230, 170);
        op2Field = createField(230, 210);
        op3Field = createField(230, 250);
        op4Field = createField(230, 290);

        add(questionField);
        add(op1Field);
        add(op2Field);
        add(op3Field);
        add(op4Field);

        // ===== CORRECT OPTION =====
        String[] options = {"Option 1", "Option 2", "Option 3", "Option 4"};
        correctBox = new JComboBox<>(options);
        correctBox.setBounds(230, 330, 150, 30);
        add(correctBox);

        // ===== BUTTONS =====
        saveBtn = createButton("Save", new Color(0, 153, 0));
        saveBtn.setBounds(230, 400, 120, 40);
        add(saveBtn);

        clearBtn = createButton("Clear", new Color(200, 140, 0));
        clearBtn.setBounds(370, 400, 120, 40);
        add(clearBtn);

        backBtn = createButton("Back", new Color(150, 0, 0));
        backBtn.setBounds(510, 400, 120, 40);
        add(backBtn);

        // ===== ACTIONS =====
        saveBtn.addActionListener(e -> saveQuestion());
        clearBtn.addActionListener(e -> clearFields());
        backBtn.addActionListener(e -> {
            new AdminDashboard(adminName);
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // ===== CREATE TEXT FIELD =====
    JTextField createField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 350, 30);
        return tf;
    }

    // ===== CREATE BUTTON =====
    JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    // ===== LOAD SUBJECTS =====
    void loadSubjects() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "SELECT DISTINCT subject FROM questions";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                subjectBox.addItem(rs.getString("subject"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== SAVE QUESTION =====
    void saveQuestion() {

        String subject = subjectBox.getSelectedItem().toString().trim();
        String question = questionField.getText().trim();
        String o1 = op1Field.getText().trim();
        String o2 = op2Field.getText().trim();
        String o3 = op3Field.getText().trim();
        String o4 = op4Field.getText().trim();

        if (subject.isEmpty() || question.isEmpty() || o1.isEmpty() || o2.isEmpty() || o3.isEmpty() || o4.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        String selected = (String) correctBox.getSelectedItem();
        String correctAnswer = "";

        if (selected.equals("Option 1")) correctAnswer = o1;
        if (selected.equals("Option 2")) correctAnswer = o2;
        if (selected.equals("Option 3")) correctAnswer = o3;
        if (selected.equals("Option 4")) correctAnswer = o4;

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "INSERT INTO questions (question, option1, option2, option3, option4, correct_answer, subject) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, question);
            pst.setString(2, o1);
            pst.setString(3, o2);
            pst.setString(4, o3);
            pst.setString(5, o4);
            pst.setString(6, correctAnswer);
            pst.setString(7, subject);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Question Added Successfully!");

            clearFields();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // ===== CLEAR =====
    void clearFields() {
        questionField.setText("");
        op1Field.setText("");
        op2Field.setText("");
        op3Field.setText("");
        op4Field.setText("");
        correctBox.setSelectedIndex(0);
    }
}