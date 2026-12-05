package quiz.application;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class login extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    JButton rules, back;
    JTextField tfname;

    login() {
        getContentPane().setBackground(new Color(0x1E1B4B));
        getContentPane().setPreferredSize(new Dimension(1100, 500));
        setLayout(null);

        java.net.URL imageUrl = ClassLoader.getSystemResource("icons/login.png");
        JLabel image = imageUrl == null
                ? new JLabel("Brain Box")
                : new JLabel(new ImageIcon(new ImageIcon(imageUrl).getImage()
                        .getScaledInstance(660, 500, Image.SCALE_SMOOTH)));
        image.setBounds(0, 0, 660, 500);
        add(image);

        JLabel heading = new JLabel("Brain Box");
        heading.setBounds(730, 60, 300, 65);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 48));
        heading.setForeground(Color.WHITE);
        add(heading);

        JLabel nameLabel = new JLabel("Enter your name");
        nameLabel.setBounds(730, 160, 300, 35);
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        nameLabel.setForeground(new Color(0xC7D2FE));
        add(nameLabel);

        tfname = new JTextField();
        tfname.setBounds(730, 205, 300, 40);
        tfname.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        add(tfname);

        rules = new JButton("Rules");
        rules.setBounds(730, 280, 140, 40);
        rules.setBackground(new Color(0xF97316));
        rules.setFont(new Font("Segoe UI", Font.BOLD, 20));
        rules.setForeground(Color.WHITE);
        rules.addActionListener(this);
        add(rules);

        back = new JButton("Back");
        back.setBounds(890, 280, 140, 40);
        back.setBackground(new Color(0xF97316));
        back.setFont(new Font("Segoe UI", Font.BOLD, 20));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == rules) {
            String name = tfname.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter your name.",
                        "Name Required",
                        JOptionPane.WARNING_MESSAGE);
                tfname.requestFocusInWindow();
                return;
            }
            setVisible(false);
            new rules(name);

        } else if (ae.getSource() == back) {
            dispose();

        }

    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(login::new);
    }

}
