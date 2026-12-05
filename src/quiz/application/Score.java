package quiz.application;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Score extends JFrame implements ActionListener {

    JButton submit, exit;

    Score(String name, int score) {

        getContentPane().setBackground(new Color(0x12061F));
        getContentPane().setPreferredSize(new Dimension(1100, 580));
        pack();
        setLocationRelativeTo(null);
        setLayout(null);

        java.net.URL imageUrl = ClassLoader.getSystemResource("icons/score.png");
        JLabel image;
        if (imageUrl == null) {
            image = new JLabel("Score");
        } else {
            ImageIcon i1 = new ImageIcon(imageUrl);
            Image i2 = i1.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
            image = new JLabel(new ImageIcon(i2));
        }
        image.setBounds(40, 140, 500, 400);
        add(image);

        JLabel heading = new JLabel("Thank You !");
        heading.setBounds(20, 40, 1060, 55);
        heading.setForeground(new Color(0xE0E7FF));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 50));
        add(heading);

        JLabel lblscore = new JLabel("Your score is " + score);
        lblscore.setBounds(620, 250, 440, 60);
        lblscore.setForeground(new Color(0xE0E7FF));
        lblscore.setFont(new Font("Segoe UI", Font.BOLD, 40));
        add(lblscore);

        submit = new JButton("Play Again");
        submit.setBounds(640, 430, 180, 55);
        submit.setBackground(new Color(0xF97316));
        submit.setFont(new Font("Segoe UI", Font.BOLD, 20));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        exit = new JButton("Exit");
        exit.setBounds(860, 430, 180, 55);
        exit.setBackground(new Color(0xF97316));
        exit.setFont(new Font("Segoe UI", Font.BOLD, 20));
        exit.setForeground(Color.WHITE);
        exit.addActionListener(this);
        add(exit);

        setVisible(true);
    }

    @Override

    public void actionPerformed(ActionEvent ae) {
        // setVisible(false);
        // new login();
        if (ae.getSource() == submit) {
            setVisible(false);
            new login();

        } else {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Score("User", 0);
    }
}
