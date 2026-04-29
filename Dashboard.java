package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {
    String username;
    JButton addPersonalDetails, updatePersonalDetails, viewPersonalDetails,
            deletePersonalDetails, checkPackage, BookPackage, viewPackage,
            ViewHotels, BookHotels, viewBookedHotels, destinations, payment, about;

    Dashboard(String username) {
        this.username = username;
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0, 120, 120));
        p1.setBounds(0, 0, 1600, 65);
        add(p1);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel icon = new JLabel(i3);
        icon.setBounds(5, 0, 70, 70);
        p1.add(icon);

        JLabel heading = new JLabel("Dashboard");
        heading.setBounds(70, 10, 700, 60);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("CALIBRI", Font.BOLD, 20));
        p1.add(heading);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0, 120, 120));
        p2.setBounds(0, 65, 300, 1000);
        add(p2);

        addPersonalDetails = new JButton("Add Personal Details");
        addPersonalDetails.setBounds(0, 0, 300, 50);
        addPersonalDetails.setForeground(new Color(0, 120, 120));
        addPersonalDetails.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        addPersonalDetails.setBackground(Color.WHITE);
        addPersonalDetails.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        addPersonalDetails.addActionListener(this);
        p2.add(addPersonalDetails);

        updatePersonalDetails = new JButton("Update Personal Details");
        updatePersonalDetails.setBounds(0, 50, 300, 50);
        updatePersonalDetails.setForeground(new Color(0, 120, 120));
        updatePersonalDetails.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        updatePersonalDetails.setBackground(Color.WHITE);
        updatePersonalDetails.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        updatePersonalDetails.addActionListener(this);
        p2.add(updatePersonalDetails);

        viewPersonalDetails = new JButton("View Personal Details");
        viewPersonalDetails.setBounds(0, 100, 300, 50);
        viewPersonalDetails.setForeground(new Color(0, 120, 120));
        viewPersonalDetails.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        viewPersonalDetails.setBackground(Color.WHITE);
        viewPersonalDetails.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        viewPersonalDetails.addActionListener(this);
        p2.add(viewPersonalDetails);

        deletePersonalDetails = new JButton("Delete Personal Details");
        deletePersonalDetails.setBounds(0, 150, 300, 50);
        deletePersonalDetails.setForeground(new Color(0, 120, 120));
        deletePersonalDetails.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        deletePersonalDetails.setBackground(Color.WHITE);
        deletePersonalDetails.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        deletePersonalDetails.addActionListener(this);
        p2.add(deletePersonalDetails);

        checkPackage = new JButton("Check Packages");
        checkPackage.setBounds(0, 200, 300, 50);
        checkPackage.setForeground(new Color(0, 120, 120));
        checkPackage.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        checkPackage.setBackground(Color.WHITE);
        checkPackage.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        checkPackage.addActionListener(this);
        p2.add(checkPackage);

        BookPackage = new JButton("Book Packages");
        BookPackage.setBounds(0, 250, 300, 50);
        BookPackage.setForeground(new Color(0, 120, 120));
        BookPackage.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        BookPackage.setBackground(Color.WHITE);
        BookPackage.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        BookPackage.addActionListener(this);
        p2.add(BookPackage);

        viewPackage = new JButton("View Packages");
        viewPackage.setBounds(0, 300, 300, 50);
        viewPackage.setForeground(new Color(0, 120, 120));
        viewPackage.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        viewPackage.setBackground(Color.WHITE);
        viewPackage.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        viewPackage.addActionListener(this);
        p2.add(viewPackage);

        ViewHotels = new JButton("View Hotels");
        ViewHotels.setBounds(0, 350, 300, 50);
        ViewHotels.setForeground(new Color(0, 120, 120));
        ViewHotels.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        ViewHotels.setBackground(Color.WHITE);
        ViewHotels.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        ViewHotels.addActionListener(this);
        p2.add(ViewHotels);

        BookHotels = new JButton("Book Hotels");
        BookHotels.setBounds(0, 400, 300, 50);
        BookHotels.setForeground(new Color(0, 120, 120));
        BookHotels.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        BookHotels.setBackground(Color.WHITE);
        BookHotels.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        BookHotels.addActionListener(this);
        p2.add(BookHotels);

        viewBookedHotels = new JButton("View Booked Hotels");
        viewBookedHotels.setBounds(0, 450, 300, 50);
        viewBookedHotels.setForeground(new Color(0, 120, 120));
        viewBookedHotels.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        viewBookedHotels.setBackground(Color.WHITE);
        viewBookedHotels.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        viewBookedHotels.addActionListener(this);
        p2.add(viewBookedHotels);

        destinations = new JButton("Destinations");
        destinations.setBounds(0, 500, 300, 50);
        destinations.setForeground(new Color(0, 120, 120));
        destinations.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        destinations.setBackground(Color.WHITE);
        destinations.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        destinations.addActionListener(this);
        p2.add(destinations);

        payment = new JButton("Payments");
        payment.setBounds(0, 550, 300, 50);
        payment.setForeground(new Color(0, 120, 120));
        payment.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        payment.setBackground(Color.WHITE);
        payment.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        payment.addActionListener(this);
        p2.add(payment);

        about = new JButton("About");
        about.setBounds(0, 600, 300, 50);
        about.setForeground(new Color(0, 120, 120));
        about.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        about.setBackground(Color.WHITE);
        about.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        about.addActionListener(this);
        p2.add(about);

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/home2.jpg"));
        Image i5 = i4.getImage().getScaledInstance(1650, 1000, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel image = new JLabel(i6);
        image.setBounds(0, 0, 1650, 1000);
        add(image);

        JLabel text = new JLabel("Travel and Toursim Management System");
        text.setBounds(650, 70, 1000, 70);
        text.setForeground(new Color(255, 215, 0));
        text.setFont(new Font("CALIBRI", Font.BOLD, 35));
        image.add(text);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addPersonalDetails) {
            new AddCustomer(username);
        } else if (ae.getSource() == updatePersonalDetails) {
            new UpdateDetails(username);
        } else if (ae.getSource() == viewPersonalDetails) {
            new ViewCustomer(username);
        } else if (ae.getSource() == deletePersonalDetails) {
            new DeleteCustomer(username);
        } else if (ae.getSource() == checkPackage) {
            new CheckPackage();
        } else if (ae.getSource() == BookPackage) {
            new BookPackage(username);
        } else if (ae.getSource() == viewPackage) {
            new ViewPackage(username);
        } else if (ae.getSource() == ViewHotels) {
            new ViewHotels();
        } else if (ae.getSource() == BookHotels) {
            new BookHotels(username);
        } else if (ae.getSource() == viewBookedHotels) {
            new ViewBookedHotels(username);
        } else if (ae.getSource() == destinations) {
            new ViewDestination();
        } else if (ae.getSource() == payment) {
            new Payment(username);
        } else if (ae.getSource() == about) {
            new About();
        }
    }

    public static void main(String[] args) {
        new Dashboard("testuser");
    }
}