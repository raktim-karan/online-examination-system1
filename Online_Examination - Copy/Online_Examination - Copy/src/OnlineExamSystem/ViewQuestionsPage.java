package OnlineExamSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class ViewQuestionsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    ArrayList<String[]> questionData = new ArrayList<>();

    public ViewQuestionsPage(String adminName) {

        setTitle("View Questions");
        setSize(900, 400);
        getContentPane().setLayout(null);

        JLabel title = new JLabel("All Questions (Admin: " + adminName + ")");
        title.setFont(new Font("Tahoma", Font.BOLD, 16));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(200, 20, 500, 30);
        getContentPane().add(title);

        
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Question");

        table = new JTable(model);
        table.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 70, 850, 260);
        getContentPane().add(scrollPane);

        
        loadQuestions();
        
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int row = table.getSelectedRow();

                String[] data = questionData.get(row);

                String message =
                        "Question:\n" + data[0] +
                        "\n\n " + data[1] +
                        "\n " + data[2] +
                        "\n " + data[3] +
                        "\n " + data[4] +
                        "\n\nCorrect Answer: " + data[5];

                JOptionPane.showMessageDialog(null, message);
            }
        });

        
        JButton backBtn = new JButton("Back");
        backBtn.setBounds(380, 333, 120, 30);
        getContentPane().add(backBtn);

        backBtn.addActionListener(e -> {
            new AdminDashboard(adminName);
            this.dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void loadQuestions() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "SELECT * FROM questions";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            model.setRowCount(0);
            questionData.clear();

            while (rs.next()) {
                int id = rs.getInt("id");
                String question = rs.getString("question");
                String o1 = rs.getString("option1");
                String o2 = rs.getString("option2");
                String o3 = rs.getString("option3");
                String o4 = rs.getString("option4");
                String correct = rs.getString("correct_answer");

                model.addRow(new Object[]{id, question});

                questionData.add(new String[]{question, o1, o2, o3, o4, correct});
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}