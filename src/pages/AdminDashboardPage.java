package pages;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class AdminDashboardPage extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public AdminDashboardPage() {

        setTitle("Admin Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);


        JLabel title = new JLabel("ADMIN DASHBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(320, 30, 400, 40);
        add(title);


        JLabel welcome = new JLabel("Welcome, Administrator");
        welcome.setFont(new Font("Arial", Font.PLAIN, 20));
        welcome.setBounds(350, 80, 300, 30);
        add(welcome);



        JButton patientButton = new JButton("Patient Records");
        patientButton.setFont(new Font("Arial", Font.BOLD, 16));
        patientButton.setBounds(80, 150, 200, 45);
        add(patientButton);



        JButton appointmentButton = new JButton("Appointments");
        appointmentButton.setFont(new Font("Arial", Font.BOLD, 16));
        appointmentButton.setBounds(300, 150, 200, 45);
        add(appointmentButton);



        JButton billingButton = new JButton("Billing");
        billingButton.setFont(new Font("Arial", Font.BOLD, 16));
        billingButton.setBounds(520, 150, 200, 45);
        add(billingButton);



        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setBounds(740, 150, 150, 45);
        add(logoutButton);



        model = new DefaultTableModel();

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(80, 250, 820, 250);
        add(scrollPane);



        patientButton.addActionListener(e -> loadPatients());


        appointmentButton.addActionListener(e -> {

            dispose();
            new AppointmentManagementPage("ADMIN");

        });


        billingButton.addActionListener(e -> {

    loadBills();

});


        logoutButton.addActionListener(e -> {

            dispose();
            new WelcomePage();

        });


        setVisible(true);
    }



    private void loadPatients() {

        model.setRowCount(0);
        model.setColumnCount(0);


        model.addColumn("Patient ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Phone");


        try {

            File file = new File("src/data/patients.txt");


            if (!file.exists()) {

                JOptionPane.showMessageDialog(this,
                        "No patient records found.");

                return;
            }


            BufferedReader reader =
                    new BufferedReader(new FileReader(file));


            String line;


            while ((line = reader.readLine()) != null) {

                String data[] = line.split(",");

                model.addRow(data);

            }


            reader.close();


        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error loading patient records.");

        }

    }
    private void loadBills() {

    model.setRowCount(0);
    model.setColumnCount(0);

    model.addColumn("Patient ID");
    model.addColumn("Consultation Fee");
    model.addColumn("Medicine Fee");
    model.addColumn("Test Fee");
    model.addColumn("Total Amount");


    try {

        File file = new File("src/data/bills.txt");

        if (!file.exists()) {

            JOptionPane.showMessageDialog(this,
                    "No bills available.");

            return;
        }


        BufferedReader reader =
                new BufferedReader(new FileReader(file));


        String line;


        while ((line = reader.readLine()) != null) {

            String data[] = line.split(",");

            model.addRow(data);

        }


        reader.close();


    } catch(Exception e) {

        JOptionPane.showMessageDialog(this,
                "Error loading bills.");

    }

}

}