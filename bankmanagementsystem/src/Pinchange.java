package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Pinchange extends JFrame implements ActionListener {
    JPasswordField pin, repin;
    JButton back, change;
    String pinnumber;


    Pinchange(String pinnumber) {
        this.pinnumber = pinnumber;


        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ICONS/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550, 850, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1550, 850);
        add(image);

        JLabel text = new JLabel("Change Your Pin");
        text.setForeground(Color.WHITE);
        //text.setBackground(Color.BLACK);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(490, 285, 1200, 35);
        image.add(text);

        JLabel pintext = new JLabel("New Pin");
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System", Font.BOLD, 16));
        pintext.setBounds(300, 335, 1200, 35);
        image.add(pintext);

        pin = new JPasswordField();
        pin.setFont(new Font("Raleway", Font.BOLD, 25));
        pin.setBounds(400, 336, 350, 22);
        image.add(pin);

        JLabel repintext = new JLabel("Re-Enter Pin");
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System", Font.BOLD, 16));
        repintext.setBounds(300, 370, 1200, 35);
        image.add(repintext);

        repin = new JPasswordField();
        repin.setFont(new Font("Raleway", Font.BOLD, 25));
        repin.setBounds(400, 374, 350, 22);
        image.add(repin);

        change = new JButton("CHANGE");
        change.setBounds(725, 455, 150, 25);
        change.addActionListener(this);
        image.add(change);


        back = new JButton("BACK");
        back.setBounds(725, 490, 150, 25);
        back.addActionListener(this);
        image.add(back);


        setSize(1550, 850);
        setLocation(0, 0);
        // setUndecorated(true);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {

        try {
            String npin = pin.getText();
            String rpin = repin.getText();

            if (!npin.equals(rpin)) {
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }
            if (npin.equals("")) {
                JOptionPane.showMessageDialog(null, " Please enter PIN  ");
                return;
            }
            if (rpin.equals("")) {
                JOptionPane.showMessageDialog(null, " Please re-enter New PIN  ");
                return;
            }
            Conn conn = new Conn();
            String query1 = "update bank set Pin = '" + rpin + "' WHERE pin = '" + pinnumber + "' ";
            String query2 = "update login set Pin = '" + rpin + "' WHERE pin = '" + pinnumber + "' ";
            String query3 = "update Signupthree set Pin = '" + rpin + "' WHERE pin = '" + pinnumber + "' ";

            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);

            JOptionPane.showMessageDialog(null, " PIN changed successfully  ");
            setVisible(false);
            new Transaction(rpin).setVisible(true);


        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public static void main(String[] args) {
        new Pinchange("").setVisible(true);

    }
}