package OnlineExamSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentDashboard extends JFrame {

    JPanel subjectPanel;

    public StudentDashboard(String username) {

        setTitle("Student Dashboard");
        setSize(792, 511);
        getContentPane().setLayout(null);

        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 214, 464);
        sidebar.setBackground(new Color(50, 90, 150));
        sidebar.setLayout(null);
        getContentPane().add(sidebar);

        JButton btnSubjects = new JButton("Select Subject");
        btnSubjects.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnSubjects.setBounds(20, 189, 150, 30);
        sidebar.add(btnSubjects);

        JButton btnResult = new JButton("View Result");
        btnResult.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnResult.setBounds(20, 248, 150, 30);
        sidebar.add(btnResult);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnLogout.setBounds(20, 302, 150, 30);
        sidebar.add(btnLogout);

        JLabel welcome = new JLabel("Welcome, " + username);
        welcome.setBounds(10, 22, 300, 30);
        welcome.setFont(new Font("Tahoma", Font.BOLD, 18));
        sidebar.add(welcome);

        JPanel mainPanel = new JPanel();
        mainPanel.setBounds(212, 0, 566, 464);
        mainPanel.setLayout(null);
        getContentPane().add(mainPanel);

        JLabel info = new JLabel("Choose a subject to start exam");
        info.setBounds(140, 70, 250, 30);
        mainPanel.add(info);

        subjectPanel = new JPanel();
        subjectPanel.setLayout(new GridLayout(0, 2, 10, 10));
        subjectPanel.setBounds(62, 135, 433, 259);
        mainPanel.add(subjectPanel);

        btnSubjects.addActionListener(e -> loadSubjects(username));

        btnResult.addActionListener(e -> {
            new ViewResultPage(username);
            this.dispose();
        });

        btnLogout.addActionListener(e -> {
            new RoleSelectionPage();
            this.dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    boolean hasAttempted(String username, String subject) {

        boolean attempted = false;

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/onlineexamdb",
                "root",
                "Amit@123"
            );

            String query = "SELECT * FROM results WHERE username=? AND subject=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, subject);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                attempted = true;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return attempted;
    }

    
    void loadSubjects(String username) {

        subjectPanel.removeAll();
        subjectPanel.setLayout(null);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/onlineexamdb",
                "root",
                "Amit@123"
            );

            String query = "SELECT DISTINCT subject FROM questions";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            JComboBox<String> subjectDropdown = new JComboBox<>();
            subjectDropdown.setBounds(100, 50, 200, 30);

            while (rs.next()) {
                subjectDropdown.addItem(rs.getString("subject"));
            }

            subjectPanel.add(subjectDropdown);

            JButton startBtn = new JButton("Start Exam");
            startBtn.setBounds(120, 120, 150, 40);

            startBtn.addActionListener(e -> {

                String selectedSubject = (String) subjectDropdown.getSelectedItem();

                if (selectedSubject == null) return;

                if (hasAttempted(username, selectedSubject)) {

                    JOptionPane.showMessageDialog(this,"You have already attempted this subject!");

                } else {

                    new ExamPage(username, selectedSubject);
                    this.dispose();
                }
            });

            subjectPanel.add(startBtn);

            subjectPanel.revalidate();
            subjectPanel.repaint();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}