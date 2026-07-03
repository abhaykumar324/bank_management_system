package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton back;
    String pinnumber;
    BalanceEnquiry(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("ICONS/Atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(1550,840, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,840);
        add(image);

        back = new JButton("BACK");
        back.setBounds(725,485,150,25);
        back.addActionListener(this);
        image.add(back);

        Conn c = new Conn();
        int balance =0;
        try {
            ResultSet rs = c.s.executeQuery("Select *  from bank where pin = '"+pinnumber+"'");

            while (rs.next()){
             if (rs.getString("type").equals("deposit")){
                 balance +=Integer.parseInt(rs.getString("amount"));

             }else{
                 balance -=Integer.parseInt(rs.getString("amount"));
             }
            }


        }catch (Exception e){
            System.out.println(e);
        }

        JLabel text = new JLabel("Your account balance is Rs "+ balance);
        text.setForeground(Color.WHITE);
        text.setBounds(420, 285, 350, 35);
        text.setFont(new Font("Raleway", Font.BOLD,20));
        image.add(text);




        setSize(1550,840);
        setLocation(0,0);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new bankmanagementsystem.Transaction(pinnumber).setVisible(true);
    }
    public static void main(String[] args){
        new BalanceEnquiry("")  ;
    }
}