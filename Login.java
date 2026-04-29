package travel.management.system;
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame {
    Login() {
        setSize(700, 400);
        setLocation(530, 250);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JPanel p1 = new JPanel();
        p1.setBackground(new Color(121, 193, 133));
        p1.setBounds(0, 0, 300, 400);
        p1.setLayout(null);
        add(p1);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(60, 90, 200, 200);
        p1.add(image);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(300, 30, 450, 300);
        add(p2);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(50, 20, 100, 25);
        lblusername.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        p2.add(lblusername);

        JTextField tfusername = new JTextField();
        tfusername.setBounds(50, 60, 200, 30);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p2.add(tfusername);

        JLabel lblpass = new JLabel("Password");
        lblpass.setBounds(50, 110, 100, 25);
        lblpass.setFont(new Font("CALIBRI", Font.PLAIN, 20));
        p2.add(lblpass);

        JPasswordField tpass = new JPasswordField();
        tpass.setBounds(50, 150, 200, 30);
        tpass.setBorder(BorderFactory.createEmptyBorder());
        p2.add(tpass);

        JButton login = new JButton("Login");
        login.setBounds(60, 200, 130, 30);
        login.setBackground(new Color(121, 193, 133));
        login.setForeground(Color.WHITE);
        login.setBorder(BorderFactory.createEmptyBorder());
        p2.add(login);

        JButton sign = new JButton("Sign Up!");
        sign.setBounds(230, 200, 130, 30);
        sign.setBackground(new Color(121, 193, 133));
        sign.setForeground(Color.WHITE);
        sign.setBorder(BorderFactory.createEmptyBorder());
        p2.add(sign);

        // Action listeners
        login.addActionListener(ae -> {
            try {
                String username = tfusername.getText();
                String password = new String(tpass.getPassword());

                Conn c = new Conn();
                String query = "select * from account where username='" + username + "' and password='" + password + "'";
                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new Loading(username);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Login! Please Sign Up first.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        sign.addActionListener(ae -> {
            setVisible(false);
            new Signup();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
