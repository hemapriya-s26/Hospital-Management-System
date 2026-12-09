// DoctorDashboardPage.java

package pages;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class DoctorDashboardPage extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public DoctorDashboardPage() {

        setTitle("Doctor Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);


        JLabel title = new JLabel("DOCTOR DASHBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(330, 30, 400, 40);
        add(title);


        JButton appointmentsButton = new JButton("View Appointments");
        appointmentsButton.setFont(new Font("Arial", Font.BOLD, 16));
        appointmentsButton.setBounds(100, 120, 230, 45);
        add(appointmentsButton);


        JButton patientsButton = new JButton("Patient Records");
        patientsButton.setFont(new Font("Arial", Font.BOLD, 16));
        patientsButton.setBounds(380, 120, 230, 45);
        add(patientsButton);


        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setBounds(660, 120, 180, 45);
        add(logoutButton);



        model = new DefaultTableModel();

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(80, 220, 800, 250);
        add(scrollPane);



        appointmentsButton.addActionListener(e -> {
            loadAppointments();
        });


        patientsButton.addActionListener(e -> {
            loadPatients();
        });


        logoutButton.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });


        setVisible(true);
    }



    private void loadAppointments() {

        model.setRowCount(0);
        model.setColumnCount(0);


        model.addColumn("Patient ID");
        model.addColumn("Doctor");
        model.addColumn("Date");
        model.addColumn("Time");


        try {

            File file = new File("src/data/appointments.txt");

            if (!file.exists()) {
                JOptionPane.showMessageDialog(this,
                        "No appointments available.");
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
                    "Error loading appointments.");
        }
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
                        "No patient records available.");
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

}