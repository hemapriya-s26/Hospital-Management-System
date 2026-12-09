package pages;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WelcomePage extends JFrame {

    public WelcomePage() {

        setTitle("Hospital Management System");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background panel
        JPanel background = new JPanel();
        background.setBounds(0, 0, 1100, 700);
        background.setBackground(new Color(235, 245, 255));
        background.setLayout(null);
        add(background);


        // Hospital title
        JLabel title = new JLabel("HOSPITAL MANAGEMENT SYSTEM");
        title.setFont(new Font("Serif", Font.BOLD, 42));
        title.setForeground(new Color(0, 70, 140));
        title.setBounds(260, 50, 650, 60);
        background.add(title);


        // Tag line
        JLabel tagline = new JLabel("Better Care... Healthier Tomorrow...");
        tagline.setFont(new Font("Serif", Font.ITALIC, 24));
        tagline.setForeground(new Color(50, 80, 120));
        tagline.setBounds(330, 120, 450, 40);
        background.add(tagline);


        // Welcome text
        JLabel welcome = new JLabel("Welcome to");
        welcome.setFont(new Font("Arial", Font.BOLD, 32));
        welcome.setForeground(new Color(20, 60, 120));
        welcome.setBounds(390, 200, 300, 40);
        background.add(welcome);


        JLabel system = new JLabel("Hospital Management System");
        system.setFont(new Font("Arial", Font.BOLD, 35));
        system.setForeground(new Color(0, 90, 170));
        system.setBounds(240, 250, 650, 50);
        background.add(system);


        JLabel message = new JLabel("Your Health, Our Priority");
        message.setFont(new Font("Serif", Font.ITALIC, 25));
        message.setForeground(new Color(80, 80, 80));
        message.setBounds(370, 320, 350, 40);
        background.add(message);



        // Buttons

        JButton patientButton = createButton(
                "Patient",
                new Color(0,120,215));

        patientButton.setBounds(780,180,220,55);
        background.add(patientButton);



        JButton doctorButton = createButton(
                "Doctor",
                new Color(0,170,90));

        doctorButton.setBounds(780,260,220,55);
        background.add(doctorButton);



        JButton adminButton = createButton(
                "Admin",
                new Color(120,60,180));

        adminButton.setBounds(780,340,220,55);
        background.add(adminButton);



        JButton exitButton = createButton(
                "Exit",
                new Color(220,50,50));

        exitButton.setBounds(780,420,220,55);
        background.add(exitButton);



        // Bottom message

        JLabel footer = new JLabel(
                "Caring Today... For A Healthier Tomorrow..."
        );

        footer.setFont(new Font("Serif",Font.BOLD,22));
        footer.setForeground(Color.WHITE);
        footer.setBounds(300,600,600,40);


        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(0,70,140));
        footerPanel.setBounds(0,580,1100,120);
        footerPanel.setLayout(null);
        footerPanel.add(footer);

        background.add(footerPanel);



        // Button actions

        patientButton.addActionListener(e -> {
            dispose();
            new PatientLoginRegistrationPage();
        });


        doctorButton.addActionListener(e -> {
            dispose();
            new DoctorLoginPage();
        });


        adminButton.addActionListener(e -> {
            dispose();
            new AdminLoginPage();
        });


        exitButton.addActionListener(e -> {
            System.exit(0);
        });



        setVisible(true);
    }



    private JButton createButton(String text, Color color){

        JButton button = new JButton(text);

        button.setFont(
                new Font("Arial",Font.BOLD,22)
        );

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createLineBorder(Color.WHITE,2)
        );


        button.addMouseListener(new MouseAdapter(){

            public void mouseEntered(MouseEvent e){

                button.setFont(
                        new Font("Arial",Font.BOLD,24)
                );

            }


            public void mouseExited(MouseEvent e){

                button.setFont(
                        new Font("Arial",Font.BOLD,22)
                );

            }

        });


        return button;
    }
}