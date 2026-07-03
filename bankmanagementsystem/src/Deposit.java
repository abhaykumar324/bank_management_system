package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;


public class Deposit extends JFrame implements ActionListener {
    JButton deposit,back;
    String pinnumber;
    JTextField amount;


    Deposit (String pinnumber){
        this.pinnumber = pinnumber;

        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ICONS/Atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550,850 ,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,850);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setForeground(Color.WHITE );
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(400,300,1200,35);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(300,350,500,25);
        image.add(amount);

        deposit = new JButton("DEPOSIT");
        deposit.setBounds(725,460,150,27);
        deposit.addActionListener(this);
        image.add(deposit);

        back = new JButton("BACK");
        back.setBounds(725,490,150,27);
        back.addActionListener(this);
        image.add(back);



        setSize(1550,850);
        setLocation(0,0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae ){
        if (ae.getSource() == deposit){
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")){
                JOptionPane.showMessageDialog(null,"Enter the amount you want to deposit");
            }
            else{
                try{
                    Conn conn = new Conn();
                    String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'deposit', '"+number+"')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+number+" Deposited successfully");
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                } catch (Exception e){
                    System.out.println(e);
                }

            }
        }else if (ae.getSource() == back){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }

    }
    public static void main(String[] args)
    {
        new Deposit("");

    }}