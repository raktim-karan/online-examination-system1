package OnlineExamSystem;

import java.awt.EventQueue;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.event.*;
import java.awt.Color;

public class RoleSelectionPage extends JFrame {

    JButton adminBtn, studentBtn;

    public RoleSelectionPage() {

        setTitle("Select Role");
        setSize(574, 332);
        getContentPane().setLayout(null);

        JLabel title = new JLabel("Select Your Role");
        title.setBounds(331, 37, 200, 30);
        getContentPane().add(title);

        adminBtn = new JButton("Admin");
        adminBtn.setBounds(329, 77, 120, 30);
        getContentPane().add(adminBtn);

        studentBtn = new JButton("Student");
        studentBtn.setBounds(329, 135, 120, 30); 
        getContentPane().add(studentBtn);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(72, 61, 139));
        panel.setBounds(0, 0, 200, 295);
        getContentPane().add(panel);

        adminBtn.addActionListener(e -> {
            new AdminLoginPage();
            this.dispose();
        });

        studentBtn.addActionListener(e -> {
            new LoginPage();
            this.dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new RoleSelectionPage();
    }
}
