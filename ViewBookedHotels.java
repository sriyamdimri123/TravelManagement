package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewBookedHotels extends JFrame implements ActionListener {

    JButton back;
    String username;

    ViewBookedHotels(String username) {
        this.username = username;
        setBounds(350, 150, 950, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("View Booked Hotels");

        JLabel heading = new JLabel("Your Booked Hotels");
        heading.setBounds(330, 15, 400, 35);
        heading.setFont(new Font("Calibri", Font.BOLD, 24));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        String[] columns = {"Hotel Name", "Location", "Price/Night", "Check-in", "Check-out", "Persons"};
        Object[][] data = fetchBookedHotels();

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
        sp.setBounds(40, 70, 860, 390);
        add(sp);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(410, 475, 120, 35);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    private Object[][] fetchBookedHotels() {
        Object[][] data = new Object[0][6];
        try {
            Conn conn = new Conn();
            String query = "select * from bookedhotels where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);

            int count = 0;
            while (rs.next()) count++;

            data = new Object[count][6];
            rs = conn.s.executeQuery(query);
            int i = 0;
            while (rs.next()) {
                data[i][0] = rs.getString("hotel_name");
                data[i][1] = rs.getString("location");
                data[i][2] = rs.getString("price");
                data[i][3] = rs.getString("checkin");
                data[i][4] = rs.getString("checkout");
                data[i][5] = rs.getString("persons");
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
        new ViewBookedHotels("aayansh");
    }
}