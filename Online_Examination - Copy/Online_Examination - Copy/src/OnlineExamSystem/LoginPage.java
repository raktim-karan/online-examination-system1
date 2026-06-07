package OnlineExamSystem;

import java.awt.EventQueue;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.Font;
import java.awt.Color;

public class LoginPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn;

    public LoginPage() {
    	getContentPane().setBackground(new Color(51, 204, 255));
        setTitle("Login");
        setSize(673, 421);
        getContentPane().setLayout(null);

        JLabel title = new JLabel("Login");
        title.setFont(new Font("Tahoma", Font.BOLD, 20));
        title.setBounds(271, 31, 100, 30);
        getContentPane().add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        userLabel.setBounds(178, 78, 113, 27);
        getContentPane().add(userLabel);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        passLabel.setBounds(177, 137, 100, 25);
        getContentPane().add(passLabel);

        usernameField = new JTextField();
        usernameField.setBounds(339, 81, 150, 25);
        getContentPane().add(usernameField);

        passwordField = new JPasswordField();
        passwordField.setBounds(339, 139, 150, 25);
        getContentPane().add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(51, 0, 255));
        loginBtn.setForeground(new Color(0, 153, 255));
        loginBtn.setFont(new Font("Tahoma", Font.BOLD, 15));
        loginBtn.setBounds(257, 219, 114, 40);
        getContentPane().add(loginBtn);

        loginBtn.addActionListener(e -> loginUser());

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        loginBtn.addActionListener(e -> loginUser());

        JButton registerBtn = new JButton("Register");
        registerBtn.setForeground(new Color(255, 0, 0));
        registerBtn.setFont(new Font("Tahoma", Font.BOLD, 15));
        registerBtn.setBounds(322, 284, 116, 30);
        getContentPane().add(registerBtn);
        
        JLabel lblNewLabel = new JLabel("New User? ");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblNewLabel.setBounds(216, 284, 100, 30);
        getContentPane().add(lblNewLabel);

        registerBtn.addActionListener(e -> {
        	new RegisterPage();
        	this.dispose();
     });
    }

    void loginUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/onlineexamdb","root","Amit@123"
            );

            
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");

                
                String role = rs.getString("role");
                String usernameDB = rs.getString("username");

                if(role.equals("admin")) {
                    JOptionPane.showMessageDialog(this, "Welcome Admin");
                    new AdminDashboard(usernameDB);
                } else {
                    JOptionPane.showMessageDialog(this, "Welcome Student");
                    new StudentDashboard(usernameDB);
                }

                this.dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}