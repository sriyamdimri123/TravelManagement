package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame implements Runnable {
    Thread t;
    String username;
    JProgressBar bar;

    public void run() {
        try {
            for (int i = 1; i <= 101; i++) {
                int max = bar.getMaximum();
                int value = bar.getValue();
                if (value < max) {
                    bar.setValue(bar.getValue() + 1);
                } else {
                    setVisible(false);
                    new Dashboard(username); // transition to Dashboard
                }
                Thread.sleep(15);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    Loading(String username) {
        this.username = username;
        t = new Thread(this);

        setBounds(500, 200, 750, 700);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel text = new JLabel("Travel and Tourism Application");
        text.setBounds(50, 20, 600, 40);
        text.setForeground(Color.BLUE);
        text.setFont(new Font("Raleway", Font.BOLD, 35));
        add(text);

        bar = new JProgressBar();
        bar.setBounds(150, 100, 300, 35);
        bar.setStringPainted(true);
        add(bar);

        JLabel loading = new JLabel("Loading, Please wait....");
        loading.setBounds(200, 140, 260, 30);
        loading.setForeground(Color.RED);
        loading.setFont(new Font("Raleway", Font.BOLD, 20));
        add(loading);

        JLabel userlabel = new JLabel("Welcome " + username);
        userlabel.setBounds(320, 450, 400, 40);
        userlabel.setForeground(Color.RED);
        userlabel.setFont(new Font("Raleway", Font.BOLD, 15));
        add(userlabel);

        t.start();
        setVisible(true);
    }

    public static void main(String[] args) {
        new Loading("testuser");
    }
}
