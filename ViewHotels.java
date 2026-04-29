package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ViewHotels extends JFrame implements ActionListener {

    JButton back, next, prev;
    JLabel labelName, labelLocation, labelType, labelRating, labelImage;
    int current = 0;

    String[][] hotels = {
            {"The Oberoi",          "New Delhi",    "Luxury",       "5 Star",   "oberoi.jpg"},
            {"Taj Mahal Palace",    "Mumbai",       "Heritage",     "5 Star",   "tajmahal.jpg"},
            {"ITC Grand Chola",     "Chennai",      "Luxury",       "5 Star",   "itcgrand.jpg"},
            {"The Leela Palace",    "Udaipur",      "Palace",       "5 Star",   "leela.jpg"},
            {"Burj Al Arab",        "Dubai",        "Ultra Luxury", "5 Star",   "burjalarab.jpg"},
            {"Marina Bay Sands",    "Singapore",    "Resort",       "5 Star",   "marinabay.jpg"},
            {"Hotel de Crillon",    "Paris",        "Historic",     "5 Star",   "crillon.jpg"},
            {"The Plaza",           "New York",     "Luxury",       "5 Star",   "plaza.jpg"},
            {"Amankora",            "Bali",         "Resort",       "5 Star",   "amankora.jpg"},
            {"Four Seasons",        "Maldives",     "Beach Resort", "5 Star",   "fourseasons.jpg"},
    };

    ViewHotels() {
        setBounds(350, 200, 1100, 500);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel text = new JLabel("Popular Hotels");
        text.setBounds(100, 10, 300, 30);
        text.setFont(new Font("Calibri", Font.PLAIN, 20));
        add(text);

        labelImage = new JLabel();
        labelImage.setBounds(550, 50, 500, 300);
        add(labelImage);

        labelName = new JLabel();
        labelName.setBounds(40, 100, 450, 50);
        labelName.setFont(new Font("Calibri", Font.BOLD, 32));
        labelName.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelName);

        labelLocation = new JLabel();
        labelLocation.setBounds(40, 160, 450, 30);
        labelLocation.setFont(new Font("Calibri", Font.PLAIN, 18));
        labelLocation.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelLocation);

        labelType = new JLabel();
        labelType.setBounds(40, 200, 450, 30);
        labelType.setFont(new Font("Calibri", Font.PLAIN, 16));
        labelType.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelType);

        labelRating = new JLabel();
        labelRating.setBounds(40, 240, 450, 30);
        labelRating.setFont(new Font("Calibri", Font.PLAIN, 16));
        labelRating.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelRating);

        prev = new JButton("< Prev");
        prev.setBackground(Color.BLACK);
        prev.setForeground(Color.WHITE);
        prev.setBounds(40, 330, 100, 25);
        prev.addActionListener(this);
        add(prev);

        next = new JButton("Next >");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(160, 330, 100, 25);
        next.addActionListener(this);
        add(next);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(40, 420, 120, 25);
        back.addActionListener(this);
        add(back);

        loadHotel();
        setVisible(true);
    }

    void loadHotel() {
        labelName.setText(hotels[current][0]);
        labelLocation.setText(hotels[current][1]);
        labelType.setText(hotels[current][2]);
        labelRating.setText("Rating: " + hotels[current][3]);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/" + hotels[current][4]));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        labelImage.setIcon(new ImageIcon(i2));
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            current = (current + 1) % hotels.length;
            loadHotel();
        } else if (ae.getSource() == prev) {
            current = (current - 1 + hotels.length) % hotels.length;
            loadHotel();
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ViewHotels();
    }
}