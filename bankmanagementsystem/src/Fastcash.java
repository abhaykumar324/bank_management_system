package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java .awt.event.*;
import java.util.Date;
import java.sql.ResultSet;

public class Fastcash extends JFrame implements ActionListener{

    JButton  deposit ,withdrawal,fastcash,ministatement,balanceenquiry,pinchange,exit;
    String pinnumber;

    Fastcash(String pinnumber){
        this.pinnumber= pinnumber;
        setLayout(null);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("ICONS/atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(1550,850, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,850);
        add(image);

        JLabel text = new JLabel("Select Withdrawal amount");
        text.setBounds(475,300,1200,35);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setForeground(Color.WHITE);
        image.add(text);

        deposit = new JButton("Rs 200");
        deposit.setBounds(280,395,150,25);
        deposit.addActionListener(this);
        image.add(deposit);

        withdrawal = new JButton("Rs 500 ");
        withdrawal.setBounds(725,395,150,25);
        withdrawal.addActionListener(this);
        image.add(withdrawal);

        fastcash = new JButton("Rs 1000");
        fastcash.setBounds(280,425,150,25);
        fastcash.addActionListener(this);
        image.add(fastcash);

        ministatement = new JButton("Rs 2500");
        ministatement.setBounds(725,425,150,25);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange = new JButton("Rs 5000");
        pinchange.setBounds(280,455,150,25);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balanceenquiry = new JButton("Rs 10000");
        balanceenquiry.setBounds(725,455,150,25);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);

        exit = new JButton("BACK");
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


        if(ae.getSource() == exit){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);

        }else {
            String amount = ((JButton)ae.getSource()).getText().substring(3);
            Conn c = new Conn();
            try{
                ResultSet rs = c.s.executeQuery("select  * from bank where pin  = '"+pinnumber+"'");
                long balance =0;
                while(rs.next())
                {
                    if (rs.getString("type").equals("deposit")){
                        balance += Long.parseLong(rs.getString("amount"));
                    }else {
                        balance -= Long.parseLong(rs.getString("amount"));
                    }
                }
                if (ae.getSource() != exit && balance <Long.parseLong(amount)){
                    JOptionPane.showMessageDialog(null ,"Insufficient balance");
                    return ;
                }

                Date date = new Date();
                String query = "insert into bank values ('"+pinnumber+"', '"+date+"', 'withdrawal', '"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs "+amount +"Debited successfully");

                setVisible(false);
                new Transaction(pinnumber).setVisible(true);

            }catch (Exception e ){
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args){

        new Fastcash("");
    }
}