package OnlineExamSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class StudentDetailsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    JLabel totalLabel, percentLabel;

    public StudentDetailsPage(String username) {

        setTitle("Student Details - " + username);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Performance: " + username);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(220, 20, 300, 30);
        add(title);

        model = new DefaultTableModel();
        model.addColumn("Subject");
        model.addColumn("Marks");
        model.addColumn("Date");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(80, 80, 520, 250);
        add(sp);

        totalLabel = new JLabel("Total: 0");
        totalLabel.setBounds(100, 350, 200, 30);
        add(totalLabel);

        percentLabel = new JLabel("Percentage: 0%");
        percentLabel.setBounds(350, 350, 200, 30);
        add(percentLabel);

        loadData(username);

        JButton back = new JButton("Back");
        back.setBounds(280, 400, 100, 30);
        add(back);

        back.addActionListener(e -> dispose());

        setVisible(true);
    }

    void loadData(String username) {

        int total = 0;
        int count = 0;

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "SELECT subject, score, exam_date FROM results WHERE username=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                String subject = rs.getString("subject");
                int score = rs.getInt("score");
                Timestamp date = rs.getTimestamp("exam_date");

                model.addRow(new Object[]{subject, score, date});

                total += score;
                count++;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        int totalMarks = count * 35;

        double percentage = (totalMarks > 0) ? ((double) total / totalMarks) * 100 : 0;
        percentLabel.setText("Percentage: " + String.format("%.2f", percentage) + "%");
        
        totalLabel.setText("Total: " + total);
    }
}