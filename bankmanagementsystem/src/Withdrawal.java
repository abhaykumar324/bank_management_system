package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.*;


public class Withdrawal extends JFrame implements ActionListener {
    JButton withdraw,back;
    String pinnumber;
    JTextField amount;


    Withdrawal (String pinnumber){
        this.pinnumber = pinnumber;

        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ICONS/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550,850 ,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1550,850);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setForeground(Color.WHITE );
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(400,300,1200,35);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(300,350,500,25);
        image.add(amount);

        withdraw = new JButton("WITHDRAW");
        withdraw.setBounds(725,460,150,27);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("BACK");
        back.setBounds(725,490,150,27);
        back.addActionListener(this);
        image.add(back);



        setSize(1550,850);
        setLocation(300,0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae ){
        if (ae.getSource() == withdraw){
            String number = amount.getText();

            if (number.equals("")){
                JOptionPane.showMessageDialog(null,"Enter the amount you want to withdraw");
                return;
            }
            else{
                try{
                    Conn conn = new Conn();
                    int balance =0;
                    ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
                    while(rs.next()){
                        String type = rs.getString("type");

                        if (type.equals("deposit")){
                            balance += Integer.parseInt(rs.getString("amount"));
                        }else if(type.equals("withdrawal")){
                            balance -= Integer.parseInt(rs.getString("amount"));

                        }
                    }
                    int withdrawal = Integer.parseInt(number) ;
                    if (withdrawal > balance){
                        JOptionPane.showMessageDialog(null,"Insufficient Balance ! Current Balance : " +balance);
                        return ;
                    }
                    //withdrawal
                    Date date = new Date();
                    String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'withdraw', '"+number+"')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+number+" withdraw successfully");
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
        new Withdrawal("");

    }}