package OnlineExamSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class ExamPage extends JFrame {

    String username, subject;

    ArrayList<String> questions = new ArrayList<>();
    ArrayList<String[]> options = new ArrayList<>();
    ArrayList<String> answers = new ArrayList<>();
    ArrayList<JButton> questionButtons = new ArrayList<>();

    int current = 0;
    int score = 0;

    int[] userAnswers;

    JLabel questionLabel, timerLabel, progressLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton nextBtn, submitBtn;

    JPanel questionPanel;

    int timeLeft = 3600;
    Timer timer;

    public ExamPage(String username, String subject) {

        this.username = username;
        this.subject = subject;

        setTitle("Exam - " + subject);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setLayout(null);
        getContentPane().setBackground(new Color(144, 238, 144));

        JLabel title = new JLabel("Subject: " + subject);
        title.setFont(new Font("Tahoma", Font.BOLD, 20));
        title.setBounds(50, 20, 400, 30);
        add(title);

        timerLabel = new JLabel("Time: 60:00");
        timerLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        timerLabel.setForeground(Color.RED);
        timerLabel.setBounds(1200, 20, 200, 30);
        add(timerLabel);

        progressLabel = new JLabel("Answered: 0 / 0");
        progressLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        progressLabel.setBounds(600, 20, 250, 30);
        add(progressLabel);

        
        questionPanel = new JPanel(null);
        questionPanel.setBounds(80, 120, 900, 500);
        questionPanel.setBackground(new Color(102, 205, 170));
        questionPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(questionPanel);

        questionLabel = new JLabel();
        questionLabel.setBounds(50, 50, 800, 30);
        questionLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        questionPanel.add(questionLabel);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        opt1.setBounds(50, 120, 800, 30);
        opt2.setBounds(50, 160, 800, 30);
        opt3.setBounds(50, 200, 800, 30);
        opt4.setBounds(50, 240, 800, 30);

        questionPanel.add(opt1);
        questionPanel.add(opt2);
        questionPanel.add(opt3);
        questionPanel.add(opt4);

        bg = new ButtonGroup();
        bg.add(opt1); bg.add(opt2); bg.add(opt3); bg.add(opt4);

        nextBtn = new JButton("Save & Next");
        nextBtn.setBounds(470, 360, 180, 40);
        questionPanel.add(nextBtn);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(670, 360, 180, 40);
        submitBtn.setBackground(new Color(255, 51, 51));
        submitBtn.setForeground(Color.WHITE);
        questionPanel.add(submitBtn);

        JPanel rightPanel = new JPanel(new GridLayout(0, 5, 10, 10));
        rightPanel.setBounds(1050, 120, 300, 500);
        rightPanel.setBorder(BorderFactory.createTitledBorder("Questions"));
        add(rightPanel);

        loadQuestions();

        if (questions.size() == 0) {
            JOptionPane.showMessageDialog(this, "No questions available!");
            dispose();
            return;
        }

        userAnswers = new int[questions.size()];
        for (int i = 0; i < userAnswers.length; i++) userAnswers[i] = -1;

        updateProgress();

        for (int i = 0; i < questions.size(); i++) {
            int index = i;

            JButton qBtn = new JButton("" + (i + 1));
            questionButtons.add(qBtn);

            qBtn.addActionListener(e -> {
                saveAnswer();
                current = index;
                showQuestion();
            });

            rightPanel.add(qBtn);
        }

        showQuestion();

        nextBtn.addActionListener(e -> nextQuestion());
        submitBtn.addActionListener(e -> submitExam());

        startTimer();

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void startTimer() {
        timer = new Timer(1000, e -> {
            timeLeft--;

            int min = timeLeft / 60;
            int sec = timeLeft % 60;

            timerLabel.setText(String.format("Time: %02d:%02d", min, sec));

            if (timeLeft <= 0) {
                timer.stop();
                finishExam();
            }
        });
        timer.start();
    }

    void loadQuestions() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "SELECT * FROM questions WHERE subject=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, subject);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                questions.add(rs.getString("question"));

                String[] opts = {
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4")
                };

                options.add(opts);
                answers.add(rs.getString("correct_answer"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void showQuestion() {
        questionLabel.setText((current + 1) + ". " + questions.get(current));

        String[] opts = options.get(current);

        opt1.setText(opts[0]);
        opt2.setText(opts[1]);
        opt3.setText(opts[2]);
        opt4.setText(opts[3]);

        bg.clearSelection();

        int ans = userAnswers[current];

        if (ans == 0) opt1.setSelected(true);
        else if (ans == 1) opt2.setSelected(true);
        else if (ans == 2) opt3.setSelected(true);
        else if (ans == 3) opt4.setSelected(true);

        updateButtonColors();
    }

    void saveAnswer() {
        if (opt1.isSelected()) userAnswers[current] = 0;
        else if (opt2.isSelected()) userAnswers[current] = 1;
        else if (opt3.isSelected()) userAnswers[current] = 2;
        else if (opt4.isSelected()) userAnswers[current] = 3;

        updateProgress();
        updateButtonColors();
    }

    void updateProgress() {
        int count = 0;
        for (int i : userAnswers) if (i != -1) count++;

        progressLabel.setText("Answered: " + count + " / " + questions.size());
    }

    void nextQuestion() {
        saveAnswer();
        if (current < questions.size() - 1) {
            current++;
            showQuestion();
        } else {
            finishExam();
        }
    }

    void submitExam() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Submit exam?", "Confirm", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            saveAnswer();
            finishExam();
        }
    }

    void updateButtonColors() {
        for (int i = 0; i < questionButtons.size(); i++) {

            JButton btn = questionButtons.get(i);

            btn.setBackground(null);
            btn.setForeground(Color.BLACK);

            if (userAnswers[i] != -1) {
                btn.setBackground(new Color(0, 180, 0));
                btn.setForeground(Color.WHITE);
            }

            if (i == current) {
                btn.setBackground(new Color(0, 120, 255));
                btn.setForeground(Color.WHITE);
            }
        }
    }

    void finishExam() {

        timer.stop();

        score = 0;

        for (int i = 0; i < questions.size(); i++) {
            if (userAnswers[i] == -1) continue;

            String selected = options.get(i)[userAnswers[i]];
            if (selected.equals(answers.get(i))) score++;
        }

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/onlineexamdb",
                    "root",
                    "Amit@123"
            );

            String query = "INSERT INTO results(username, subject, score, exam_date) VALUES (?, ?, ?, NOW())";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, subject);
            pst.setInt(3, score);

            pst.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        JOptionPane.showMessageDialog(this, "Score: " + score);

        new StudentDashboard(username);
        dispose();
    }
}