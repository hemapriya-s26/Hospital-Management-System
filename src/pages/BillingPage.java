package pages;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class BillingPage extends JFrame {

    private JTextField patientIdField;
    private JTextField consultationField;
    private JTextField medicineField;
    private JTextField testField;
    private JTextField totalField;

    private String currentUser;

    public BillingPage(String currentUser) {

        this.currentUser = currentUser;

        setTitle("Billing");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("HOSPITAL BILLING");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(280, 20, 350, 40);
        add(title);

        JLabel patientLabel = new JLabel("Patient ID");
        patientLabel.setFont(new Font("Arial", Font.BOLD, 18));
        patientLabel.setBounds(180, 90, 150, 30);
        add(patientLabel);

        patientIdField = new JTextField(currentUser.equals("ADMIN") ? "" : currentUser);
        patientIdField.setBounds(360, 90, 220, 30);
        if (!currentUser.equals("ADMIN")) {
            patientIdField.setEditable(false);
        }
        add(patientIdField);

        JLabel consultationLabel = new JLabel("Consultation Fee");
        consultationLabel.setFont(new Font("Arial", Font.BOLD, 18));
        consultationLabel.setBounds(180, 150, 170, 30);
        add(consultationLabel);

        consultationField = new JTextField();
        consultationField.setBounds(360, 150, 220, 30);
        add(consultationField);

        JLabel medicineLabel = new JLabel("Medicine Fee");
        medicineLabel.setFont(new Font("Arial", Font.BOLD, 18));
        medicineLabel.setBounds(180, 210, 170, 30);
        add(medicineLabel);

        medicineField = new JTextField();
        medicineField.setBounds(360, 210, 220, 30);
        add(medicineField);

        JLabel testLabel = new JLabel("Test Fee");
        testLabel.setFont(new Font("Arial", Font.BOLD, 18));
        testLabel.setBounds(180, 270, 170, 30);
        add(testLabel);

        testField = new JTextField();
        testField.setBounds(360, 270, 220, 30);
        add(testField);

        JLabel totalLabel = new JLabel("Total Amount");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setBounds(180, 330, 170, 30);
        add(totalLabel);

        totalField = new JTextField();
        totalField.setBounds(360, 330, 220, 30);
        totalField.setEditable(false);
        add(totalField);

        JButton calculateButton = new JButton("Calculate");
        calculateButton.setBounds(180, 410, 140, 45);
        calculateButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(calculateButton);

        JButton saveButton = new JButton("Save Bill");
        saveButton.setBounds(370, 410, 140, 45);
        saveButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(saveButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(560, 410, 140, 45);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(backButton);

        calculateButton.addActionListener(e -> {

            try {

                double consultation = Double.parseDouble(consultationField.getText());
                double medicine = Double.parseDouble(medicineField.getText());
                double test = Double.parseDouble(testField.getText());

                double total = consultation + medicine + test;

                totalField.setText(String.valueOf(total));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid amounts.");
            }

        });

        saveButton.addActionListener(e -> {

            if (totalField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Calculate total first.");
                return;
            }

            try {

                FileWriter writer = new FileWriter("src/data/bills.txt", true);

                writer.write(
                        patientIdField.getText() + "," +
                        consultationField.getText() + "," +
                        medicineField.getText() + "," +
                        testField.getText() + "," +
                        totalField.getText() + "\n"
                );

                writer.close();

                JOptionPane.showMessageDialog(this, "Bill Saved Successfully.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving bill.");
            }

        });

        backButton.addActionListener(e -> {

            dispose();

            if (this.currentUser.equals("ADMIN")) {
                new AdminDashboardPage();
            } else {
                new PatientDashboardPage(this.currentUser);
            }

        });

        setVisible(true);
    }
}