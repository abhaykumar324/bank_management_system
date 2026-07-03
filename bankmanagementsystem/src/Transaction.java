package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java .awt.event.*;

public class Transaction extends JFrame implements ActionListener{

    JButton  deposit ,withdrawal,fastcash,ministatement,balanceenquiry,pinchange,exit;
    String pinnumber;

    Transaction(String pinnumber){
        this.pinnumber= pinnumber;
        setLayout(null);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("ICONS/Atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(1550,850, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,850);
        add(image);

        JLabel text = new JLabel("Please select your transaction");
        text.setBounds(475,300,1200,35);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setForeground(Color.WHITE);
        image.add(text);

        deposit = new JButton("DEPOSIT");
        deposit.setBounds(280,395,150,25);
        deposit.addActionListener(this);
        image.add(deposit);

        withdrawal = new JButton("CASH WITHDRAWAL");
        withdrawal.setBounds(725,395,150,25);
        withdrawal.addActionListener(this);
        image.add(withdrawal);

        fastcash = new JButton("FAST CASH");
        fastcash.setBounds(280,425,150,25);
        fastcash.addActionListener(this);
        image.add(fastcash);

        ministatement = new JButton("MINI STATEMENT");
        ministatement.setBounds(725,425,150,25);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange = new JButton("PIN CHANGE");
        pinchange.setBounds(280,455,150,25);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balanceenquiry = new JButton("BALANCE ENQUIRY");
        balanceenquiry.setBounds(725,455,150,25);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);

        exit = new JButton("EXIT");
        exit.setBounds(725,490,150,25);
        exit.addActionListener(this);
        image.add(exit);


        setSize(1550,850);
        setLocation(0,0);
        setUndecorated(true);
        setVisible(true);
    }

    //public void actionPerformed(ActionEvent ae){
    // if(ae.getSource()==exit){
    // System.exit(0);
    //}

    // }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource() == deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);

        } else if(ae.getSource() == withdrawal){
            setVisible(false);
            new Withdrawal(pinnumber).setVisible(true);
            // new Withdrawal(pinnumber);

        } else if(ae.getSource() == fastcash){
            setVisible(false);
            new Fastcash(pinnumber).setVisible(true);
            // new FastCash(pinnumber);

        } else if(ae.getSource() == ministatement){
          
            new bankmanagementsystem.MiniStatement(pinnumber).setVisible(true);
            // new MiniStatement(pinnumber);

        } else if(ae.getSource() == balanceenquiry){
            setVisible(false);
            new bankmanagementsystem.BalanceEnquiry(pinnumber).setVisible(true);
            // new BalanceEnquiry(pinnumber);

        } else if(ae.getSource() == pinchange){
            setVisible(false);
            new Pinchange(pinnumber).setVisible(true);
            // new PinChange(pinnumber);

        } else if(ae.getSource() == exit){
            System.exit(0);
        }
    }

    public static void main(String[] args){

        new Transaction("");
    }
}