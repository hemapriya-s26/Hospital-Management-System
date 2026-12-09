package pages;
import javax.swing.*;
import java.awt.*;

public class DoctorLoginPage extends JFrame {

    private JTextField doctorIdField;
    private JPasswordField passwordField;

    public DoctorLoginPage() {

        setTitle("Doctor Login");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("DOCTOR LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(300, 40, 300, 40);
        add(title);

        JLabel idLabel = new JLabel("Doctor ID");
        idLabel.setFont(new Font("Arial", Font.BOLD, 18));
        idLabel.setBounds(220, 160, 120, 30);
        add(idLabel);

        doctorIdField = new JTextField();
        doctorIdField.setBounds(360, 160, 250, 35);
        add(doctorIdField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passwordLabel.setBounds(220, 230, 120, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(360, 230, 250, 35);
        add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBounds(250, 340, 140, 45);
        add(loginButton);

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBounds(450, 340, 140, 45);
        add(backButton);

        loginButton.addActionListener(e -> {

            String doctorId = doctorIdField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (doctorId.equals("doctor") && password.equals("1234")) {
                dispose();
                new DoctorDashboardPage();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Doctor ID or Password.");
            }

        });

        backButton.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });

        setVisible(true);
    }
}