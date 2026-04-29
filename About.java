package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class About extends JFrame implements ActionListener {

    JButton close;

    About() {
        setBounds(400, 180, 650, 500);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("About");

        // Top banner
        JPanel banner = new JPanel();
        banner.setLayout(null);
        banner.setBackground(new Color(0, 120, 120));
        banner.setBounds(0, 0, 650, 80);
        add(banner);

        JLabel lblTitle = new JLabel("Travel & Tourism Management System");
        lblTitle.setBounds(80, 10, 500, 35);
        lblTitle.setFont(new Font("Calibri", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);
        banner.add(lblTitle);

        JLabel lblSub = new JLabel("Your one-stop travel management solution");
        lblSub.setBounds(140, 45, 400, 25);
        lblSub.setFont(new Font("Calibri", Font.ITALIC, 15));
        lblSub.setForeground(new Color(255, 215, 0));
        banner.add(lblSub);

        // About content
        JLabel lblVersion = new JLabel("Version: 1.0.0");
        lblVersion.setBounds(50, 110, 300, 25);
        lblVersion.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblVersion);

        JLabel lblDev = new JLabel("Developed By: Your Team Name");
        lblDev.setBounds(50, 145, 400, 25);
        lblDev.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblDev);

        JLabel lblTech = new JLabel("Technology: Java Swing + MySQL");
        lblTech.setBounds(50, 180, 400, 25);
        lblTech.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblTech);

        JLabel lblDesc = new JLabel("<html><body style='width: 520px'>"
                + "This system allows users to manage their travel plans efficiently. "
                + "Features include personal detail management, package booking, hotel booking, "
                + "destination browsing, and payment processing — all from a single dashboard."
                + "</body></html>");
        lblDesc.setBounds(50, 225, 540, 80);
        lblDesc.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(lblDesc);

        JSeparator sep = new JSeparator();
        sep.setBounds(50, 320, 540, 5);
        sep.setForeground(new Color(0, 120, 120));
        add(sep);

        JLabel lblContact = new JLabel("Contact: support@travelmanagementsystem.com");
        lblContact.setBounds(50, 335, 500, 25);
        lblContact.setFont(new Font("Calibri", Font.PLAIN, 15));
        lblContact.setForeground(new Color(0, 120, 120));
        add(lblContact);

        JLabel lblYear = new JLabel("© 2025 Travel & Tourism Management System. All rights reserved.");
        lblYear.setBounds(50, 365, 560, 25);
        lblYear.setFont(new Font("Calibri", Font.ITALIC, 13));
        lblYear.setForeground(Color.GRAY);
        add(lblYear);

        close = new JButton("Close");
        close.setBackground(new Color(0, 120, 120));
        close.setForeground(Color.WHITE);
        close.setFont(new Font("Calibri", Font.BOLD, 15));
        close.setBounds(260, 410, 120, 35);
        close.addActionListener(this);
        add(close);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new About();
    }
}