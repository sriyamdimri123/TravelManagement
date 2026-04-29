package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable {
    Thread thread = new Thread(this);

    Splash() {
        setSize(1200, 600);
        setLocation(150, 150);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/New.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(1200, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        setVisible(true);
        thread.start();
    }

    public void run() {
        try {
            Thread.sleep(2000);
            setVisible(false);
            // Transition directly to Login
            new Login();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash();
    }
}
