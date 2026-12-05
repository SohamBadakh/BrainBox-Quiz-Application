package quiz.application;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class rules extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    String name;
    JButton start, back;

    rules(String name) {
        this.name = name;

        getContentPane().setBackground(new Color(0x1E1B4B));
        getContentPane().setPreferredSize(new Dimension(800, 550));
        pack();
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel heading = new JLabel("Welcome " + name + " to Brain Box");
        heading.setBounds(50, 30, 700, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        add(heading);

        JLabel rules = new JLabel();
        rules.setText("<html><body>" + "1. Read every question carefully before selecting an answer.<br><br>"
                + "2. Each question has only one correct answer.<br><br>"
                + "3. Select the option you think is correct.<br><br>"
                + "4. You cannot change an answer after moving to the next question.<br><br>"
                + "5. Do not refresh or close the application during the quiz.<br><br>"
                + "6. Complete the quiz within the given time limit.<br><br>"
                + "7. Each correct answer earns one point.<br><br>"
                + "8. No negative marking is applied for wrong answers.<br><br>"
                + "9. Your final score will be shown after submitting the quiz.<br><br>"
                + "10. Try to answer all questions before clicking Submit." + "</body></html>");
        rules.setBounds(50, 90, 700, 360);
        rules.setVerticalAlignment(SwingConstants.TOP);
        rules.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        rules.setForeground(new Color(0xE0E7FF));
        add(rules);

        back = new JButton("Back");
        back.setBounds(250, 480, 130, 35);
        back.setBackground(new Color(0xF97316));
        back.setFont(new Font("Segoe UI", Font.BOLD, 20));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        start = new JButton("Start");
        start.setBounds(420, 480, 130, 35);
        start.setBackground(new Color(0xF97316));
        start.setFont(new Font("Segoe UI", Font.BOLD, 20));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);

        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);

    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new rules("User"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new login();
            //dispose();
        }
    }

}
