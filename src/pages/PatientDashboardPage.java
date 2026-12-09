package pages;

import javax.swing.*;

import utils.FileManager;

import java.awt.*;

public class PatientDashboardPage extends JFrame {

    private String patientId;

    public PatientDashboardPage(String patientId) {

        this.patientId = patientId;

        setTitle("Patient Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);


        JLabel title = new JLabel("PATIENT DASHBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(280, 40, 400, 40);
        add(title);


        JLabel welcome = new JLabel("Welcome Patient : " + this.patientId);
        welcome.setFont(new Font("Arial", Font.PLAIN, 20));
        welcome.setBounds(300, 100, 350, 30);
        add(welcome);



        JButton appointmentButton = new JButton("Book Appointment");
        appointmentButton.setFont(new Font("Arial", Font.BOLD, 18));
        appointmentButton.setBounds(280, 170, 320, 50);
        add(appointmentButton);



        JButton billingButton = new JButton("Create Bill");
        billingButton.setFont(new Font("Arial", Font.BOLD, 18));
        billingButton.setBounds(280, 250, 320, 50);
        add(billingButton);



        JButton viewBillButton = new JButton("View My Bill");
        viewBillButton.setFont(new Font("Arial", Font.BOLD, 18));
        viewBillButton.setBounds(280, 330, 320, 50);
        add(viewBillButton);



        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 18));
        logoutButton.setBounds(280, 410, 320, 50);
        add(logoutButton);



        appointmentButton.addActionListener(e -> {

            dispose();
            new AppointmentManagementPage(patientId);

        });



        billingButton.addActionListener(e -> {

            dispose();
            new BillingPage(patientId);

        });



        viewBillButton.addActionListener(e -> {

    String billDetails = FileManager.getBillDetails(patientId);

    JOptionPane.showMessageDialog(
            this,
            billDetails,
            "My Bill Details",
            JOptionPane.INFORMATION_MESSAGE
    );

});


        logoutButton.addActionListener(e -> {

            dispose();
            new WelcomePage();

        });



        setVisible(true);
    }
}