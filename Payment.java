package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Payment extends JFrame implements ActionListener {

    JButton pay, back;
    JComboBox<String> comboType;
    JTextField tfAmount, tfCardNumber, tfCardHolder, tfExpiry, tfCVV;
    JLabel labelStatus;
    String username;

    Payment(String username) {
        this.username = username;
        setBounds(400, 150, 700, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Payments");

        JLabel heading = new JLabel("Payment Portal");
        heading.setBounds(240, 15, 250, 35);
        heading.setFont(new Font("Calibri", Font.BOLD, 24));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        JLabel lblType = new JLabel("Payment Type:");
        lblType.setBounds(50, 70, 150, 25);
        lblType.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblType);

        comboType = new JComboBox<>(new String[]{"Credit Card", "Debit Card", "Net Banking", "UPI"});
        comboType.setBounds(200, 70, 200, 25);
        comboType.setBackground(Color.WHITE);
        comboType.setFont(new Font("Calibri", Font.PLAIN, 15));
        comboType.addActionListener(this);
        add(comboType);

        JLabel lblAmount = new JLabel("Amount (₹):");
        lblAmount.setBounds(50, 115, 150, 25);
        lblAmount.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblAmount);

        tfAmount = new JTextField();
        tfAmount.setBounds(200, 115, 200, 25);
        tfAmount.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(tfAmount);

        JLabel lblCardHolder = new JLabel("Card Holder:");
        lblCardHolder.setBounds(50, 160, 150, 25);
        lblCardHolder.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblCardHolder);

        tfCardHolder = new JTextField();
        tfCardHolder.setBounds(200, 160, 200, 25);
        tfCardHolder.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(tfCardHolder);

        JLabel lblCardNumber = new JLabel("Card Number:");
        lblCardNumber.setBounds(50, 205, 150, 25);
        lblCardNumber.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblCardNumber);

        tfCardNumber = new JTextField();
        tfCardNumber.setBounds(200, 205, 200, 25);
        tfCardNumber.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(tfCardNumber);

        JLabel lblExpiry = new JLabel("Expiry (MM/YY):");
        lblExpiry.setBounds(50, 250, 150, 25);
        lblExpiry.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblExpiry);

        tfExpiry = new JTextField();
        tfExpiry.setBounds(200, 250, 200, 25);
        tfExpiry.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(tfExpiry);

        JLabel lblCVV = new JLabel("CVV:");
        lblCVV.setBounds(50, 295, 150, 25);
        lblCVV.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblCVV);

        tfCVV = new JTextField();
        tfCVV.setBounds(200, 295, 200, 25);
        tfCVV.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(tfCVV);

        labelStatus = new JLabel("");
        labelStatus.setBounds(150, 345, 400, 25);
        labelStatus.setFont(new Font("Calibri", Font.BOLD, 15));
        add(labelStatus);

        pay = new JButton("Pay Now");
        pay.setBackground(new Color(0, 120, 120));
        pay.setForeground(Color.WHITE);
        pay.setFont(new Font("Calibri", Font.BOLD, 15));
        pay.setBounds(120, 395, 150, 35);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(290, 395, 120, 35);
        back.addActionListener(this);
        add(back);

        // Summary panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setLayout(null);
        summaryPanel.setBackground(new Color(240, 255, 255));
        summaryPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 120), 2));
        summaryPanel.setBounds(450, 70, 200, 120);
        add(summaryPanel);

        JLabel lblSummary = new JLabel("Payment Summary");
        lblSummary.setBounds(20, 10, 180, 25);
        lblSummary.setFont(new Font("Calibri", Font.BOLD, 14));
        lblSummary.setForeground(new Color(0, 120, 120));
        summaryPanel.add(lblSummary);

        JLabel lblUser = new JLabel("User: " + username);
        lblUser.setBounds(20, 40, 180, 20);
        lblUser.setFont(new Font("Calibri", Font.PLAIN, 13));
        summaryPanel.add(lblUser);

        JLabel lblSecure = new JLabel("🔒 Secured Payment");
        lblSecure.setBounds(20, 70, 180, 20);
        lblSecure.setFont(new Font("Calibri", Font.PLAIN, 13));
        lblSecure.setForeground(new Color(0, 150, 0));
        summaryPanel.add(lblSecure);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == comboType) {
            String type = (String) comboType.getSelectedItem();
            boolean isCard = type.equals("Credit Card") || type.equals("Debit Card");
            tfCardNumber.setEnabled(isCard);
            tfCardHolder.setEnabled(isCard);
            tfExpiry.setEnabled(isCard);
            tfCVV.setEnabled(isCard);
        } else if (ae.getSource() == pay) {
            String amount     = tfAmount.getText();
            String cardHolder = tfCardHolder.getText();
            String cardNumber = tfCardNumber.getText();
            String expiry     = tfExpiry.getText();
            String cvv        = tfCVV.getText();
            String type       = (String) comboType.getSelectedItem();

            if (amount.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the amount!");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "insert into payment values('"
                        + username + "', '" + type + "', '" + amount + "', '"
                        + cardHolder + "', '" + cardNumber + "', '" + expiry + "', '" + cvv + "')";
                conn.s.executeUpdate(query);
                labelStatus.setForeground(new Color(0, 150, 0));
                labelStatus.setText("✔ Payment of ₹" + amount + " Successful!");
                JOptionPane.showMessageDialog(null, "Payment Successful!");
            } catch (Exception e) {
                e.printStackTrace();
                labelStatus.setForeground(Color.RED);
                labelStatus.setText("✘ Payment Failed. Try again.");
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Payment("aayansh");
    }
}