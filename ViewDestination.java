package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ViewDestination extends JFrame implements ActionListener {

    JButton back, next, prev;
    JLabel labelName, labelCountry, labelType, labelBest, labelImage;
    int current = 0;

    String[][] destinations = {
            {"Manali",      "India",        "Hill Station",  "Oct - Feb", "manali.jpg"},
            {"Goa",         "India",        "Beach",         "Nov - Mar", "goa.jpg"},
            {"Jaipur",      "India",        "Heritage",      "Oct - Mar", "jaipur.jpg"},
            {"Dubai",       "UAE",          "City Tour",     "Nov - Apr", "dubai.jpg"},
            {"Paris",       "France",       "Romantic",      "Apr - Jun", "paris.jpg"},
            {"Bali",        "Indonesia",    "Beach/Culture", "Apr - Oct", "bali.jpg"},
            {"Maldives",    "Maldives",     "Beach/Luxury",  "Nov - Apr", "maldives.jpg"},
            {"New York",    "USA",          "City Tour",     "Apr - Jun", "newyork.jpg"},
            {"Shimla",      "India",        "Hill Station",  "Dec - Feb", "shimla.jpg"},
            {"Singapore",   "Singapore",    "City Tour",     "Feb - Apr", "singapore.jpg"},
    };

    ViewDestination() {
        setBounds(350, 200, 1100, 500);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel text = new JLabel("Popular Destinations");
        text.setBounds(100, 10, 300, 30);
        text.setFont(new Font("Calibri", Font.PLAIN, 20));
        add(text);

        labelImage = new JLabel();
        labelImage.setBounds(550, 50, 500, 300);
        add(labelImage);

        labelName = new JLabel();
        labelName.setBounds(40, 130, 400, 50);
        labelName.setFont(new Font("Calibri", Font.BOLD, 36));
        labelName.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelName);

        labelCountry = new JLabel();
        labelCountry.setBounds(40, 190, 400, 30);
        labelCountry.setFont(new Font("Calibri", Font.PLAIN, 18));
        labelCountry.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelCountry);

        labelType = new JLabel();
        labelType.setBounds(40, 225, 400, 30);
        labelType.setFont(new Font("Calibri", Font.PLAIN, 16));
        labelType.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelType);

        labelBest = new JLabel();
        labelBest.setBounds(40, 260, 400, 30);
        labelBest.setFont(new Font("Calibri", Font.PLAIN, 16));
        labelBest.setHorizontalAlignment(SwingConstants.CENTER);
        add(labelBest);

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

        loadDestination();
        setVisible(true);
    }

    void loadDestination() {
        labelName.setText(destinations[current][0]);
        labelCountry.setText(destinations[current][1]);
        labelType.setText(destinations[current][2]);
        labelBest.setText("Best Time: " + destinations[current][3]);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/" + destinations[current][4]));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        labelImage.setIcon(new ImageIcon(i2));
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            current = (current + 1) % destinations.length;
            loadDestination();
        } else if (ae.getSource() == prev) {
            current = (current - 1 + destinations.length) % destinations.length;
            loadDestination();
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ViewDestination();
    }
}