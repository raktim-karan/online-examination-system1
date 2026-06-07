package OnlineExamSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.Color;

public class AdminLoginPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn;

    public AdminLoginPage() {
    	getContentPane().setBackground(new Color(127, 255, 212));
    	setLocation(0, 10);

        setTitle("Admin Login");
        setSize(772, 460);
        getContentPane().setLayout(null);

        JLabel title = new JLabel("Admin Login");
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        title.setBounds(301, 40, 121, 45);
        getContentPane().add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        userLabel.setBounds(240, 150, 100, 25);
        getContentPane().add(userLabel);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        passLabel.setBounds(240, 190, 100, 25);
        getContentPane().add(passLabel);

        usernameField = new JTextField();
        usernameField.setBounds(340, 151, 150, 25);
        getContentPane().add(usernameField);

        passwordField = new JPasswordField();
        passwordField.setBounds(340, 190, 150, 25);
        getContentPane().add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setFont(new Font("Tahoma", Font.BOLD, 13));
        loginBtn.setBounds(301, 253, 121, 38);
        getContentPane().add(loginBtn);

        loginBtn.addActionListener(e -> loginAdmin());

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void loginAdmin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/onlineexamdb",
                "root",
                "Amit@123"
            );

            String query = "SELECT * FROM users WHERE username=? AND password=? AND role='admin'";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Admin Login Successful!");
                new AdminDashboard(username);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}