package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewPackage extends JFrame implements ActionListener {

    JButton back;
    String username;

    ViewPackage(String username) {
        this.username = username;
        setBounds(350, 150, 900, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("View Booked Packages");

        JLabel heading = new JLabel("Your Booked Packages");
        heading.setBounds(300, 15, 400, 35);
        heading.setFont(new Font("Calibri", Font.BOLD, 24));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        // Table columns
        String[] columns = {"Package Name", "Duration", "Type", "Price", "Booking Date"};

        // Fetch data from DB
        Object[][] data = fetchPackages();

        JTable table = new JTable(data, columns) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table.setFont(new Font("Calibri", Font.PLAIN, 15));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Calibri", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(0, 120, 120));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(0, 180, 170));

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40, 70, 810, 380);
        add(sp);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(390, 470, 120, 35);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    private Object[][] fetchPackages() {
        Object[][] data = new Object[0][5];
        try {
            Conn conn = new Conn();
            String query = "select * from bookpackage where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);

            // Count rows
            int count = 0;
            while (rs.next()) count++;

            data = new Object[count][5];

            // Reset
            rs = conn.s.executeQuery(query);
            int i = 0;
            while (rs.next()) {
                data[i][0] = rs.getString("package_name");
                data[i][1] = rs.getString("duration");
                data[i][2] = rs.getString("type");
                data[i][3] = rs.getString("price");
                data[i][4] = rs.getString("booking_date");
                i++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new ViewPackage("aayansh");
    }
}