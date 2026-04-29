package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookHotels extends JFrame implements ActionListener {

    JButton book, back;
    JComboBox<String> comboHotel;
    JTextField tfCheckin, tfCheckout, tfPersons;
    JLabel labelPrice;
    String username;

    String[][] hotelData = {
            {"The Oberoi",       "New Delhi",    "₹ 15,000/night"},
            {"Taj Mahal Palace", "Mumbai",       "₹ 18,000/night"},
            {"ITC Grand Chola",  "Chennai",      "₹ 12,000/night"},
            {"The Leela Palace", "Udaipur",      "₹ 20,000/night"},
            {"Burj Al Arab",     "Dubai",        "₹ 50,000/night"},
            {"Marina Bay Sands", "Singapore",    "₹ 35,000/night"},
            {"Hotel de Crillon", "Paris",        "₹ 40,000/night"},
            {"The Plaza",        "New York",     "₹ 30,000/night"},
            {"Amankora",         "Bali",         "₹ 25,000/night"},
            {"Four Seasons",     "Maldives",     "₹ 45,000/night"},
    };

    BookHotels(String username) {
        this.username = username;
        setBounds(400, 180, 700, 480);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Book Hotels");

        JLabel heading = new JLabel("Book a Hotel");
        heading.setBounds(240, 15, 250, 35);
        heading.setFont(new Font("Calibri", Font.BOLD, 24));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        JLabel lblHotel = new JLabel("Select Hotel:");
        lblHotel.setBounds(50, 70, 150, 25);
        lblHotel.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblHotel);

        String[] hotelNames = new String[hotelData.length];
        for (int i = 0; i < hotelData.length; i++) {
            hotelNames[i] = hotelData[i][0] + " - " + hotelData[i][1];
        }
        comboHotel = new JComboBox<>(hotelNames);
        comboHotel.setBounds(200, 70, 300, 25);
        comboHotel.setBackground(Color.WHITE);
        comboHotel.setFont(new Font("Calibri", Font.PLAIN, 15));
        comboHotel.addActionListener(this);
        add(comboHotel);

        JLabel lblPrice = new JLabel("Price per Night:");
        lblPrice.setBounds(50, 115, 150, 25);
        lblPrice.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblPrice);

        labelPrice = new JLabel(hotelData[0][2]);
        labelPrice.setBounds(200, 115, 200, 25);
        labelPrice.setFont(new Font("Calibri", Font.BOLD, 16));
        labelPrice.setForeground(new Color(0, 120, 120));
        add(labelPrice);

        JLabel lblCheckin = new JLabel("Check-in Date:");
        lblCheckin.setBounds(50, 160, 150, 25);
        lblCheckin.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblCheckin);

        tfCheckin = new JTextField("DD-MM-YYYY");
        tfCheckin.setBounds(200, 160, 200, 25);
        tfCheckin.setFont(new Font("Calibri", Font.PLAIN, 15));
        tfCheckin.setForeground(Color.GRAY);
        tfCheckin.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tfCheckin.getText().equals("DD-MM-YYYY")) {
                    tfCheckin.setText("");
                    tfCheckin.setForeground(Color.BLACK);
                }
            }
        });
        add(tfCheckin);

        JLabel lblCheckout = new JLabel("Check-out Date:");
        lblCheckout.setBounds(50, 205, 150, 25);
        lblCheckout.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblCheckout);

        tfCheckout = new JTextField("DD-MM-YYYY");
        tfCheckout.setBounds(200, 205, 200, 25);
        tfCheckout.setFont(new Font("Calibri", Font.PLAIN, 15));
        tfCheckout.setForeground(Color.GRAY);
        tfCheckout.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tfCheckout.getText().equals("DD-MM-YYYY")) {
                    tfCheckout.setText("");
                    tfCheckout.setForeground(Color.BLACK);
                }
            }
        });
        add(tfCheckout);

        JLabel lblPersons = new JLabel("No. of Persons:");
        lblPersons.setBounds(50, 250, 150, 25);
        lblPersons.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblPersons);

        tfPersons = new JTextField();
        tfPersons.setBounds(200, 250, 200, 25);
        tfPersons.setFont(new Font("Calibri", Font.PLAIN, 15));
        add(tfPersons);

        book = new JButton("Book Now");
        book.setBackground(new Color(0, 120, 120));
        book.setForeground(Color.WHITE);
        book.setFont(new Font("Calibri", Font.BOLD, 15));
        book.setBounds(120, 330, 150, 35);
        book.addActionListener(this);
        add(book);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(290, 330, 120, 35);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == comboHotel) {
            int idx = comboHotel.getSelectedIndex();
            labelPrice.setText(hotelData[idx][2]);
        } else if (ae.getSource() == book) {
            String hotelName = hotelData[comboHotel.getSelectedIndex()][0];
            String location  = hotelData[comboHotel.getSelectedIndex()][1];
            String price     = hotelData[comboHotel.getSelectedIndex()][2];
            String checkin   = tfCheckin.getText();
            String checkout  = tfCheckout.getText();
            String persons   = tfPersons.getText();

            if (checkin.isEmpty() || checkout.isEmpty() || persons.isEmpty()
                    || checkin.equals("DD-MM-YYYY") || checkout.equals("DD-MM-YYYY")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
                return;
            }

            try {
                Conn conn = new Conn();
                String query = "insert into bookedhotels values('"
                        + username + "', '" + hotelName + "', '" + location + "', '"
                        + price + "', '" + checkin + "', '" + checkout + "', '" + persons + "')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Hotel Booked Successfully!");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new BookHotels("aayansh");
    }
}