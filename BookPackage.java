package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.awt.event.*;

public class BookPackage extends JFrame implements ActionListener{
    Choice c;
    JTextField tfperson;
    String username;
    JLabel labelusername, labelid, labelphone, labelnumber, labeltot;
    JButton checkPrice, bookPackage, back;

    BookPackage(String username) {
        this.username = username;
        setBounds(350, 200, 1100, 500);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel text = new JLabel("BOOK Package");
        text.setBounds(100, 10, 200, 30);
        text.setFont(new Font("Calibri", Font.PLAIN, 20));
        add(text);

        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(40, 70, 100, 20);
        lblusername.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblusername);

        labelusername = new JLabel();
        labelusername.setBounds(250, 70, 200, 20);
        add(labelusername);

        JLabel lblpack = new JLabel("Select Package");
        lblpack.setBounds(40, 110, 150, 20);
        lblpack.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblpack);

        c = new Choice();
        c.add("Ultra Premium");
        c.add("Premium");
        c.add("Economy");
        c.setBounds(250, 110, 200, 20);
        add(c);

        JLabel lblpass = new JLabel("Total Persons");
        lblpass.setFont(new Font("Calibri", Font.PLAIN, 16));
        lblpass.setBounds(40, 150, 150, 25);
        add(lblpass);

        tfperson = new JTextField("1");
        tfperson.setBounds(250, 150, 200, 25);
        add(tfperson);

        JLabel id = new JLabel("ID");
        id.setBounds(40, 190, 150, 20);
        id.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(id);

        labelid = new JLabel();
        labelid.setBounds(250, 190, 200, 25);
        add(labelid);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(40, 230, 150, 25);
        lblphone.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblphone);

        labelphone = new JLabel();
        labelphone.setBounds(250, 230, 200, 25);
        add(labelphone);

        JLabel lblnum = new JLabel("Number");
        lblnum.setBounds(40, 270, 150, 25);
        lblnum.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblnum);

        labelnumber = new JLabel();
        labelnumber.setBounds(250, 270, 200, 25);
        add(labelnumber);

        JLabel lbltot = new JLabel("Total Price");
        lbltot.setBounds(40, 310, 150, 25);
        lbltot.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lbltot);

        labeltot = new JLabel();
        labeltot.setBounds(250, 310, 200, 25);
        add(labeltot);

        try {
            Conn conn = new Conn();
            String query = "select * from customer where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            while (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        checkPrice = new JButton("Check Price");
        checkPrice.setBackground(Color.BLACK);
        checkPrice.setForeground(Color.WHITE);
        checkPrice.setBounds(60,380,120,25);
        checkPrice.addActionListener(this);
        add(checkPrice);

        bookPackage = new JButton("Book Package");
        bookPackage.setBackground(Color.BLACK);
        bookPackage.setForeground(Color.WHITE);
        bookPackage.setBounds(200,380,120,25);
        bookPackage.addActionListener(this);
        add(bookPackage);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(340,380,120,25);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookpackage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550,50, 500, 300);
        add(image);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == checkPrice)
        {
            String pack = c.getSelectedItem();
            int cost = 0;
            if(pack.equals("Ultra Premium")){
                cost = cost + 12000;
            }
            else if(pack.equals("Premium")){
                cost = cost + 7500;
            }
            else{
                cost += 3999;
            }
            int persons = Integer.parseInt(tfperson.getText());
            cost *= persons;
            labeltot.setText("Rs "+ cost);
        }else if(ae.getSource() == bookPackage)
        {
            try{
                Conn ce  = new Conn();
                ce.s.executeUpdate("insert into bookpackage values('"+labelusername.getText()+"', '"+c.getSelectedItem()+"', '"+tfperson.getText()+"', '"+labelid.getText()+"', '"+labelnumber.getText()+"', '"+labelphone.getText()+"', '"+labeltot.getText()+"')");
                JOptionPane.showMessageDialog(null, "Package Booked successfully !");
                setVisible(false);
            }catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new BookPackage("aayansh");
    }
}