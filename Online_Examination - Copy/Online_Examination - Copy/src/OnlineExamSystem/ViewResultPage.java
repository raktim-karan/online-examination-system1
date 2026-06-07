package OnlineExamSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.awt.Font;
import java.awt.Color;

public class ViewResultPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    JLabel totalLabel, percentLabel, statusLabel;

    public ViewResultPage(String username) {
        getContentPane().setBackground(new Color(102, 204, 255));

        setTitle("Result Dashboard");
        setSize(800, 550);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel title = new JLabel("Result Summary - " + username);
        title.setBounds(230, 20, 350, 30);
        title.setFont(new Font("Tahoma", Font.BOLD, 20));
        getContentPane().add(title);

        // ===== TABLE =====
        model = new DefaultTableModel();
        model.addColumn("Subject");
        model.addColumn("Marks");
        model.addColumn("Date");

        table = new JTable(model);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.setRowHeight(25);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(100, 80, 600, 250);
        getContentPane().add(sp);

        // ===== TOTAL =====
        totalLabel = new JLabel("Total: ");
        totalLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        totalLabel.setBounds(150, 350, 200, 30);
        getContentPane().add(totalLabel);

        // ===== PERCENT =====
        percentLabel = new JLabel("Percentage: ");
        percentLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        percentLabel.setBounds(400, 350, 200, 30);
        getContentPane().add(percentLabel);

        // ===== STATUS =====
        statusLabel = new JLabel("Status: ");
        statusLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        statusLabel.setBounds(324, 390, 200, 30);
        getContentPane().add(statusLabel);

        loadResults(username);

        // ===== BACK BUTTON =====
        JButton back = new JButton("Back");
        back.setFont(new Font("Tahoma", Font.BOLD, 15));
        back.setBounds(330, 440, 120, 35);
        getContentPane().add(back);

        back.addActionListener(e -> {
            new StudentDashboard(username);
            this.dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void loadResults(String username) {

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

            model.setRowCount(0);

            while (rs.next()) {

                String subject = rs.getString("subject");
                int score = rs.getInt("score");

                Timestamp date = rs.getTimestamp("exam_date");
                String formattedDate = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm").format(date);
                model.addRow(new Object[]{
                		subject,
                		score, 
                		date.toString()
                		});
                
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

        totalLabel.setText("Total Marks: " + total);
        percentLabel.setText("Percentage: " + percentage + "%");

        // ===== PASS / FAIL LOGIC =====
        if (percentage >= 40) {
            statusLabel.setText("Status: PASS");
            statusLabel.setForeground(new Color(0, 153, 0)); // green
        } else {
            statusLabel.setText("Status: FAIL");
            statusLabel.setForeground(Color.RED);
        }
    }
}