package pages;
import utils.FileManager;
import javax.swing.*;
import java.awt.*;

public class PatientLoginRegistrationPage extends JFrame {

    private JTextField nameField;
    private JTextField ageField;
    private JTextField phoneField;
    private JTextField patientIdField;

    public PatientLoginRegistrationPage() {

        setTitle("Patient Login & Registration");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Patient Login & Registration");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(250, 30, 400, 40);
        add(title);

        JLabel idLabel = new JLabel("Patient ID");
        idLabel.setBounds(180, 110, 120, 30);
        idLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(idLabel);

        patientIdField = new JTextField();
        patientIdField.setBounds(340, 110, 250, 30);
        add(patientIdField);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(180, 170, 120, 30);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(340, 170, 250, 30);
        add(nameField);

        JLabel ageLabel = new JLabel("Age");
        ageLabel.setBounds(180, 230, 120, 30);
        ageLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(ageLabel);

        ageField = new JTextField();
        ageField.setBounds(340, 230, 250, 30);
        add(ageField);

        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(180, 290, 120, 30);
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(340, 290, 250, 30);
        add(phoneField);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(180, 390, 140, 45);
        registerButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(registerButton);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(380, 390, 140, 45);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(loginButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(580, 390, 140, 45);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(backButton);

        registerButton.addActionListener(e -> {

            if (patientIdField.getText().trim().isEmpty()
                    || nameField.getText().trim().isEmpty()
                    || ageField.getText().trim().isEmpty()
                    || phoneField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            FileManager.savePatient(
                    patientIdField.getText(),
                    nameField.getText(),
                    ageField.getText(),
                    phoneField.getText()
            );

            JOptionPane.showMessageDialog(this, "Registration Successful.");
        });

        loginButton.addActionListener(e -> {

            if (FileManager.patientExists(patientIdField.getText())) {
                dispose();
                new PatientDashboardPage(patientIdField.getText());
            } else {
                JOptionPane.showMessageDialog(this, "Patient ID not found.");
            }

        });

        backButton.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });

        setVisible(true);
    }
}