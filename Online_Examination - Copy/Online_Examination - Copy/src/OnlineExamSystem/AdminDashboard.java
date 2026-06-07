package OnlineExamSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends JFrame {

    JTable table;
    DefaultTableModel model;

    JLabel card1, card2, card3;

    public AdminDashboard(String username) {

        setTitle("Admin Dashboard");
        setSize(900, 520);
        getContentPane().setLayout(null);
        getContentPane().setBackground(new Color(230, 240, 255));

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 240, 520);
        sidebar.setBackground(new Color(30, 45, 70));
        sidebar.setLayout(null);
        add(sidebar);

        JLabel welcome = new JLabel("Welcome Admin");
        welcome.setForeground(Color.WHITE);
        welcome.setBounds(20, 20, 200, 30);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 16));
        sidebar.add(welcome);

        JButton btnDashboard = createMenuButton("Dashboard");
        btnDashboard.setBounds(40, 120, 150, 35);
        sidebar.add(btnDashboard);

        JButton btnAddQ = createMenuButton("Add Question");
        btnAddQ.setBounds(40, 170, 150, 35);
        sidebar.add(btnAddQ);

        JButton btnViewQ = createMenuButton("View Questions");
        btnViewQ.setBounds(40, 220, 150, 35);
        sidebar.add(btnViewQ);

        JButton btnStudents = createMenuButton("Students Data");
        btnStudents.setBounds(40, 270, 150, 35);
        sidebar.add(btnStudents);

        JButton btnLogout = createMenuButton("Logout");
        btnLogout.setBounds(40, 320, 150, 35);
        sidebar.add(btnLogout);

        // ===== TOP CARDS =====
        card1 = createCard("Total Students: 0");
        card1.setBounds(270, 40, 180, 40);
        add(card1);

        card2 = createCard("Total Exams: 0");
        card2.setBounds(460, 40, 180, 40);
        add(card2);

        card3 = createCard("Avg Score: 0");
        card3.setBounds(650, 40, 180, 40);
        add(card3);

        // ===== TABLE =====
        model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Username");
        model.addColumn("Status");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(50, 90, 150));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(270, 100, 560, 300);
        add(scrollPane);

        loadStudentData();
        loadStats();

        // ===== BUTTON ACTIONS =====
        btnLogout.addActionListener(e -> {
            new RoleSelectionPage();
            dispose();
        });

        btnAddQ.addActionListener(e -> {
            new AddQuestionPage(username);
            dispose();
        });

        btnViewQ.addActionListener(e -> {
            new ViewQuestionsPage(username);
            dispose();
        });

        btnStudents.addActionListener(e -> openStudentDetails());

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // ===== BUTTON STYLE =====
    JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(70, 130, 180));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(100, 160, 220));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(70, 130, 180));
            }
        });

        return btn;
    }

    // ===== CARD STYLE =====
    JLabel createCard(String text) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setOpaque(true);
        lbl.setBackground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return lbl;
    }

    // ===== LOAD STUDENTS (CLEAN TABLE) =====
    void loadStudentData() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "SELECT users.name, users.username, COUNT(results.username) AS attempts " +
                    "FROM users LEFT JOIN results ON users.username = results.username " +
                    "WHERE users.role = 'student' " +
                    "GROUP BY users.username, users.name";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {

                String name = rs.getString("name");
                String username = rs.getString("username");
                int attempts = rs.getInt("attempts");

                String status = (attempts > 0) ? "Attempted" : "Not Attempted";

                model.addRow(new Object[]{name, username, status});
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== LOAD TOP STATS =====
    void loadStats() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            // Total Students
            ResultSet rs1 = con.createStatement().executeQuery("SELECT COUNT(*) FROM users WHERE role='student'");
            if (rs1.next()) {
                card1.setText("Total Students: " + rs1.getInt(1));
            }

            // Total Exams (subjects)
            ResultSet rs2 = con.createStatement().executeQuery("SELECT COUNT(DISTINCT subject) FROM questions");
            if (rs2.next()) {
                card2.setText("Total Exams: " + rs2.getInt(1));
            }

            // Avg Score
            ResultSet rs3 = con.createStatement().executeQuery(
            	    "SELECT AVG(total_score) FROM (" +
            	    "   SELECT username, SUM(score) AS total_score " +
            	    "   FROM results " +
            	    "   GROUP BY username" +
            	    ") AS student_scores"
            	);
            if (rs3.next()) {
                card3.setText("Avg Score: " + String.format("%.2f", rs3.getDouble(1)));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== OPEN STUDENT DETAILS =====
    void openStudentDetails() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student first");
            return;
        }

        String username = (String) model.getValueAt(row, 1);

        new StudentDetailsPage(username);
    }
}