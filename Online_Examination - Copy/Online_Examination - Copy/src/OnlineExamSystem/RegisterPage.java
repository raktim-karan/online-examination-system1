package OnlineExamSystem;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;

public class RegisterPage extends JFrame {

    JTextField nameField, usernameField;
    JPasswordField passwordField, confirmPasswordField;
    JButton registerBtn;

    public RegisterPage() {
    	getContentPane().setBackground(new Color(250, 250, 210));
        setTitle("Student Registration");
        setSize(730, 468);
        getContentPane().setLayout(null);

        // Labels
        JLabel title = new JLabel("Student Registration");
        title.setFont(new Font("Sylfaen", Font.BOLD, 20));
        title.setBackground(Color.WHITE);
        title.setBounds(279, 41, 200, 52);
        getContentPane().add(title);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        nameLabel.setBounds(229, 130, 100, 25);
        getContentPane().add(nameLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        userLabel.setBounds(229, 170, 100, 25);
        getContentPane().add(userLabel);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        passLabel.setBounds(229, 210, 100, 25);
        getContentPane().add(passLabel);

        JLabel confirmPassLabel = new JLabel("Confirm Password:");
        confirmPassLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        confirmPassLabel.setBounds(228, 250, 150, 25);
        getContentPane().add(confirmPassLabel);

        nameField = new JTextField();
        nameField.setBounds(362, 131, 150, 25);
        getContentPane().add(nameField);

        usernameField = new JTextField();
        usernameField.setBounds(362, 171, 150, 25);
        getContentPane().add(usernameField);

        passwordField = new JPasswordField();
        passwordField.setBounds(362, 211, 150, 25);
        getContentPane().add(passwordField);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(362, 251, 150, 25);
        getContentPane().add(confirmPasswordField);

        registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(255, 204, 204));
        registerBtn.setFont(new Font("Times New Roman", Font.BOLD, 15));
        registerBtn.setBounds(296, 312, 136, 42);
        getContentPane().add(registerBtn);

        registerBtn.addActionListener(e -> registerUser());

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void registerUser() {
        String name = nameField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if(name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        if(!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineexamdb", "root", "Amit@123");

            String query = "INSERT INTO users(name, username, password, role) VALUES (?, ?, ?, 'student')";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, username);
            pst.setString(3, password);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registration Successful!");

            nameField.setText("");
            usernameField.setText("");
            passwordField.setText("");
            confirmPasswordField.setText("");
            new LoginPage();   // go to login page
            this.dispose();    // close register page

        } catch(Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RegisterPage();
    }
}