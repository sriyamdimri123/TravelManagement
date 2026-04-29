package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Signup extends JFrame implements ActionListener {
    JButton create, back;
    JTextField tfusername, tname;
    JPasswordField tpass;   // safer than plain JTextField

    Signup() {
        setBounds(350,200,900,360);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setBackground(new Color(121, 193, 133));
        p1.setBounds(0, 0, 450, 400);
        p1.setLayout(null);
        add(p1);

        JLabel lblusername = new JLabel("User Id");
        lblusername.setFont(new Font("CALIBRI", Font.BOLD, 15));
        lblusername.setBounds(50,20,125,25);
        p1.add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(200, 20, 150,25);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfusername);

        JLabel lblname = new JLabel("Name");
        lblname.setFont(new Font("CALIBRI", Font.BOLD, 15));
        lblname.setBounds(50,60,125,25);
        p1.add(lblname);

        tname = new JTextField();
        tname.setBounds(200, 60, 150,25);
        tname.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tname);

        JLabel lblpass = new JLabel("Password");
        lblpass.setFont(new Font("CALIBRI", Font.BOLD, 15));
        lblpass.setBounds(50,100,125,25);
        p1.add(lblpass);

        tpass = new JPasswordField();
        tpass.setBounds(200, 100, 150,25);
        tpass.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tpass);

        create = new JButton("Create");
        create.setBackground(Color.BLACK);
        create.setForeground(Color.WHITE);
        create.setBorder(BorderFactory.createEmptyBorder());
        create.setBounds(200, 130, 80, 25);
        create.addActionListener(this);
        p1.add(create);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBorder(BorderFactory.createEmptyBorder());
        back.setBounds(290, 130, 80, 25);
        back.addActionListener(this);
        p1.add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/sgnu.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(580,50,250, 250);
        add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == create) {
            String username = tfusername.getText();
            String name = tname.getText();
            String pass = new String(tpass.getPassword());

            String query = "insert into account values('"+username+"', '"+name+"', '"+pass+"')";
            try {
                Conn c = new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Account Created successfully!");
                setVisible(false);
                new Login();   // back to login after signup
            } catch(Exception e) {
                e.printStackTrace();
            }
        } else if(ae.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
