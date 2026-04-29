package travel.management.system;

import javax.swing.*;
import java.sql.*;
import java.awt.event.*;
import java.awt.*;

public class ViewCustomer extends JFrame implements ActionListener{
    JButton back;
    ViewCustomer(String Username){
            setBounds(450, 180, 870, 625);
            getContentPane().setBackground(Color.WHITE);
            setLayout(null);

            JLabel lblusername = new JLabel("Username: ");
            lblusername.setBounds(30,50,150,25);
            add(lblusername);

            JLabel labelusername = new JLabel();
            labelusername.setBounds(120,50,150,25);
            add(labelusername);

            JLabel lblid = new JLabel("id");
            lblid.setBounds(30,110,150,25);
            add(lblid);

            JLabel labelid = new JLabel();
            labelid.setBounds(120,110,150,25);
            add(labelid);

            JLabel lblnumber = new JLabel("Number: ");
            lblnumber.setBounds(30,170,150,25);
            add(lblnumber);

            JLabel labelnumber = new JLabel();
            labelnumber.setBounds(120,170,150,25);
            add(labelnumber);

            JLabel lblname = new JLabel("Name: ");
            lblname.setBounds(30,230,150,25);
            add(lblname);

            JLabel labelname = new JLabel();
            labelname.setBounds(120,230,150,25);
            add(labelname);

            JLabel lblgender = new JLabel("Gender: ");
            lblgender.setBounds(30,290,150,25);
            add(lblgender);

            JLabel labelgender = new JLabel();
            labelgender.setBounds(120,290,150,25);
            add(labelgender);

            JLabel lblcountry = new JLabel("Country: ");
            lblcountry.setBounds(500,50,150,25);
            add(lblcountry);

            JLabel labelcountry = new JLabel();
            labelcountry.setBounds(590,50,150,25);
            add(labelcountry);

            JLabel lbladdress = new JLabel("Address: ");
            lbladdress.setBounds(500,110,150,25);
            add(lbladdress);

            JLabel labeladress = new JLabel();
            labeladress.setBounds(590,110,150,25);
            add(labeladress);

            JLabel lblphone = new JLabel("Phone: ");
            lblphone.setBounds(500,170,150,25);
            add(lblphone);

            JLabel labelphone = new JLabel();
            labelphone.setBounds(590,170,150,25);
            add(labelphone);

            JLabel lblemail = new JLabel("Email: ");
            lblemail.setBounds(500,230,150,25);
            add(lblemail);

            JLabel labelemail = new JLabel();
            labelemail.setBounds(590,230,150,25);
            add(labelemail);

            back = new JButton("Back");
            back.setBackground(Color.BLACK);
            back.setForeground(Color.WHITE);
            back.setBounds(200,350,100,25);
            back.addActionListener(this);
            add(back);

            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/viewall.jpg"));
            Image i2 = i1.getImage().getScaledInstance(600,200, Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel image = new JLabel(i3);
            image.setBounds(80, 400, 600,200);
            add(image);

            try {
                    Conn conn = new Conn();
                    String query = "select * from customer where username = '" + Username + "'";
                    ResultSet rs = conn.s.executeQuery(query);
                    while (rs.next()) {
                            labelusername.setText(rs.getString("username"));
                            labelid.setText(rs.getString("id"));
                            labelnumber.setText(rs.getString("number"));
                            labelname.setText(rs.getString("name"));
                            labelgender.setText(rs.getString("gender"));
                            labelcountry.setText(rs.getString("country"));
                            labeladress.setText(rs.getString("address"));
                            labelphone.setText(rs.getString("phone"));
                            labelemail.setText(rs.getString("email"));
                    }
            }
            catch(Exception e)
            {
                    e.printStackTrace();
            }

                setVisible(true);
        }
        public void actionPerformed(ActionEvent ae)
        {
                setVisible(false);
        }

    public static void main(String[] args) {
        new ViewCustomer("aayansh");
    }
}
