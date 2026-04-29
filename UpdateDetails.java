package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateDetails extends JFrame implements ActionListener {

    JTextField tfAddress, tfMobile, tfEmail;
    JLabel labelUsername, labelName;
    JButton update, back;
    String username;

    UpdateDetails(String username) {
        this.username = username;
        setBounds(350, 200, 700, 480);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Update Personal Details");

        // Heading
        JLabel heading = new JLabel("Update Personal Details");
        heading.setBounds(200, 20, 300, 30);
        heading.setFont(new Font("Calibri", Font.BOLD, 22));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        JSeparator sep = new JSeparator();
        sep.setBounds(40, 58, 600, 5);
        sep.setForeground(new Color(0, 120, 120));
        add(sep);

        // Username (read only)
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(50, 80, 150, 25);
        lblUsername.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblUsername);

        labelUsername = new JLabel();
        labelUsername.setBounds(220, 80, 200, 25);
        labelUsername.setFont(new Font("Calibri", Font.BOLD, 16));
        labelUsername.setForeground(new Color(0, 120, 120));
        add(labelUsername);

        // Name (read only)
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 120, 150, 25);
        lblName.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblName);

        labelName = new JLabel();
        labelName.setBounds(220, 120, 200, 25);
        labelName.setFont(new Font("Calibri", Font.BOLD, 16));
        labelName.setForeground(new Color(0, 120, 120));
        add(labelName);

        // Address (editable)
        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(50, 165, 150, 25);
        lblAddress.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblAddress);

        tfAddress = new JTextField();
        tfAddress.setBounds(220, 165, 250, 28);
        tfAddress.setFont(new Font("Calibri", Font.PLAIN, 15));
        tfAddress.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 120), 1));
        add(tfAddress);

        // Mobile (editable)
        JLabel lblMobile = new JLabel("Mobile Number:");
        lblMobile.setBounds(50, 210, 150, 25);
        lblMobile.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblMobile);

        tfMobile = new JTextField();
        tfMobile.setBounds(220, 210, 250, 28);
        tfMobile.setFont(new Font("Calibri", Font.PLAIN, 15));
        tfMobile.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 120), 1));
        add(tfMobile);

        // Email (editable)
        JLabel lblEmail = new JLabel("Email Address:");
        lblEmail.setBounds(50, 255, 150, 25);
        lblEmail.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(220, 255, 250, 28);
        tfEmail.setFont(new Font("Calibri", Font.PLAIN, 15));
        tfEmail.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 120), 1));
        add(tfEmail);

        // Info label
        JLabel lblInfo = new JLabel("* Username and Name cannot be changed");
        lblInfo.setBounds(50, 300, 350, 20);
        lblInfo.setFont(new Font("Calibri", Font.ITALIC, 13));
        lblInfo.setForeground(Color.GRAY);
        add(lblInfo);

        // Buttons
        update = new JButton("Update");
        update.setBackground(new Color(0, 120, 120));
        update.setForeground(Color.WHITE);
        update.setFont(new Font("Calibri", Font.BOLD, 15));
        update.setBounds(130, 360, 130, 35);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(280, 360, 130, 35);
        back.addActionListener(this);
        add(back);

        // Load existing data from DB
        try {
            Conn conn = new Conn();
            String query = "select * from customer where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            if (rs.next()) {
                labelUsername.setText(rs.getString("username"));
                labelName.setText(rs.getString("name"));
                tfAddress.setText(rs.getString("address"));
                tfMobile.setText(rs.getString("phone"));
                tfEmail.setText(rs.getString("email"));
            } else {
                JOptionPane.showMessageDialog(null, "No customer record found. Please add details first.");
                setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == update) {
            String address = tfAddress.getText().trim();
            String mobile  = tfMobile.getText().trim();
            String email   = tfEmail.getText().trim();

            // Basic validation
            if (address.isEmpty() || mobile.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
                return;
            }

            if (mobile.length() < 10) {
                JOptionPane.showMessageDialog(null, "Please enter a valid mobile number!");
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(null, "Please enter a valid email address!");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "update customer set address = '" + address
                        + "', phone = '" + mobile
                        + "', email = '" + email
                        + "' where username = '" + username + "'";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details Updated Successfully!");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new UpdateDetails("aayansh");
    }
}