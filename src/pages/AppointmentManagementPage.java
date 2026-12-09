package pages;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class AppointmentManagementPage extends JFrame {

    private JTextField patientIdField;
    private JTextField doctorField;
    private JTextField dateField;
    private JTextField timeField;
    private JTextArea appointmentArea;

    private String currentUser;

    public AppointmentManagementPage(String currentUser) {

        this.currentUser = currentUser;

        setTitle("Appointment Management");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("APPOINTMENT MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(200, 20, 500, 35);
        add(title);

        JLabel patientLabel = new JLabel("Patient ID");
        patientLabel.setBounds(60, 90, 120, 30);
        patientLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(patientLabel);

        patientIdField = new JTextField(currentUser.equals("ADMIN") ? "" : currentUser);
        patientIdField.setBounds(180, 90, 220, 30);
        if (!currentUser.equals("ADMIN")) {
            patientIdField.setEditable(false);
        }
        add(patientIdField);

        JLabel doctorLabel = new JLabel("Doctor");
        doctorLabel.setBounds(60, 140, 120, 30);
        doctorLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(doctorLabel);

        doctorField = new JTextField();
        doctorField.setBounds(180, 140, 220, 30);
        add(doctorField);

        JLabel dateLabel = new JLabel("Date");
        dateLabel.setBounds(60, 190, 120, 30);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(180, 190, 220, 30);
        add(dateField);

        JLabel timeLabel = new JLabel("Time");
        timeLabel.setBounds(60, 240, 120, 30);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(timeLabel);

        timeField = new JTextField();
        timeField.setBounds(180, 240, 220, 30);
        add(timeField);

        JButton saveButton = new JButton("Book Appointment");
        saveButton.setBounds(80, 320, 260, 45);
        saveButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(saveButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(80, 380, 260, 45);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(refreshButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(80, 440, 260, 45);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(backButton);

        appointmentArea = new JTextArea();
        appointmentArea.setEditable(false);
        appointmentArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(appointmentArea);
        scrollPane.setBounds(450, 90, 380, 400);
        add(scrollPane);

        saveButton.addActionListener(e -> saveAppointment());

        refreshButton.addActionListener(e -> loadAppointments());

        backButton.addActionListener(e -> {
            dispose();
            if (currentUser.equals("ADMIN")) {
                new AdminDashboardPage();
            } else {
                new PatientDashboardPage(currentUser);
            }
        });

        loadAppointments();

        setVisible(true);
    }

    private void saveAppointment() {

        if (patientIdField.getText().trim().isEmpty()
                || doctorField.getText().trim().isEmpty()
                || dateField.getText().trim().isEmpty()
                || timeField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {

            FileWriter writer = new FileWriter("src/data/appointments.txt", true);

            writer.write(
                    patientIdField.getText() + "," +
                    doctorField.getText() + "," +
                    dateField.getText() + "," +
                    timeField.getText() + "\n"
            );

            writer.close();

            JOptionPane.showMessageDialog(this, "Appointment Booked Successfully.");

            doctorField.setText("");
            dateField.setText("");
            timeField.setText("");

            loadAppointments();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving appointment.");
        }
    }

    private void loadAppointments() {

        appointmentArea.setText("");

        try {

            File file = new File("src/data/appointments.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                if (currentUser.equals("ADMIN") || line.startsWith(currentUser + ",")) {
                    appointmentArea.append(line + "\n");
                }
            }

            reader.close();

        } catch (Exception ex) {
            appointmentArea.setText("Unable to load appointments.");
        }
    }
}