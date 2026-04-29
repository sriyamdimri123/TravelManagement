package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteCustomer extends JFrame implements ActionListener {

    JButton delete, back;
    JLabel labelUsername, labelName;
    String username;

    DeleteCustomer(String username) {
        this.username = username;
        setBounds(400, 200, 600, 350);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Delete Personal Details");

        JLabel heading = new JLabel("Delete Customer Details");
        heading.setBounds(150, 20, 300, 30);
        heading.setFont(new Font("Calibri", Font.BOLD, 22));
        add(heading);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(60, 80, 150, 25);
        lblUsername.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblUsername);

        labelUsername = new JLabel();
        labelUsername.setBounds(200, 80, 200, 25);
        labelUsername.setFont(new Font("Calibri", Font.BOLD, 16));
        add(labelUsername);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(60, 120, 150, 25);
        lblName.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblName);

        labelName = new JLabel();
        labelName.setBounds(200, 120, 200, 25);
        labelName.setFont(new Font("Calibri", Font.BOLD, 16));
        add(labelName);

        JLabel lblWarning = new JLabel("⚠ This action cannot be undone!");
        lblWarning.setBounds(130, 180, 300, 25);
        lblWarning.setFont(new Font("Calibri", Font.BOLD, 15));
        lblWarning.setForeground(Color.RED);
        add(lblWarning);

        delete = new JButton("Delete");
        delete.setBackground(Color.RED);
        delete.setForeground(Color.WHITE);
        delete.setFont(new Font("Calibri", Font.BOLD, 15));
        delete.setBounds(100, 240, 120, 35);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(250, 240, 120, 35);
        back.addActionListener(this);
        add(back);

        // Load customer details
        try {
            Conn conn = new Conn();
            String query = "select * from customer where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            if (rs.next()) {
                labelUsername.setText(rs.getString("username"));
                labelName.setText(rs.getString("name"));
            } else {
                labelUsername.setText(username);
                labelName.setText("No record found");
                delete.setEnabled(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete all details for: " + username + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    Conn conn = new Conn();
                    String query = "delete from customer where username = '" + username + "'";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Customer details deleted successfully!");
                    setVisible(false);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new DeleteCustomer("aayansh");
    }
}