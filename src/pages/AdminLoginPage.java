package pages;
import javax.swing.*;
import java.awt.*;

public class AdminLoginPage extends JFrame {

    private JTextField adminIdField;
    private JPasswordField passwordField;

    public AdminLoginPage() {

        setTitle("Admin Login");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("ADMIN LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(320, 40, 250, 40);
        add(title);

        JLabel idLabel = new JLabel("Admin ID");
        idLabel.setFont(new Font("Arial", Font.BOLD, 18));
        idLabel.setBounds(220, 170, 120, 30);
        add(idLabel);

        adminIdField = new JTextField();
        adminIdField.setBounds(360, 170, 250, 35);
        add(adminIdField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passwordLabel.setBounds(220, 240, 120, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(360, 240, 250, 35);
        add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBounds(250, 350, 140, 45);
        add(loginButton);

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(450, 350, 140, 45);
        add(backButton);

        loginButton.addActionListener(e -> {

            String adminId = adminIdField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (adminId.equals("admin") && password.equals("admin123")) {
                dispose();
                new AdminDashboardPage();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin ID or Password.");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });

        setVisible(true);
    }
}