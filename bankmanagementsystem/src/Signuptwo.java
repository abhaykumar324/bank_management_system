package bankmanagementsystem;



import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;

public class Signuptwo extends JFrame implements ActionListener {

    JTextField nameTextField, fnameTextField, dobTextField, emailTextField, pan, aadhar, stateTextField, pinTextField;
    JButton next;
    JRadioButton syes, sno, eyes,eno;

    JDateChooser dateChooser;
    JComboBox religion,Category,education,occupation,Income;
    String Formo;
    Signuptwo(String Formo) {
        this.Formo = Formo;

        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");




        JLabel additionaldetails = new JLabel("page 2: Additional Details");
        additionaldetails.setFont(new Font("raleway", Font.BOLD, 22));
        additionaldetails.setBounds(290, 75, 400, 30);
        add(additionaldetails);

        JLabel Religion = new JLabel("Religion");
        Religion.setFont(new Font("Raleway", Font.BOLD, 20));
        Religion.setBounds(100, 130, 100, 30);
        add(Religion);

        String valReligion[] ={"Hindu" , "Muslim", "Sikh", "Christian", "Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300, 130, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);




        JLabel category = new JLabel("Category");
        category.setFont(new Font("raleway", Font.BOLD, 20));
        category.setBounds(100, 175, 200, 30);
        add(category);

        String valCategory[] = {"General","OBC","SC","ST","Other",};
        Category = new JComboBox(valCategory);
        Category.setBounds(300, 175, 400, 30);
        Category.setBackground(Color.WHITE);
        add(Category);

        JLabel income = new JLabel("Income");
        income.setFont(new Font("raleway", Font.BOLD, 20));
        income.setBounds(100, 240, 200, 30);
        add( income);

        String Incomecategory[] = {"Null","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000",};
        Income = new JComboBox(Incomecategory);
        Income.setBounds(300, 240, 400, 30);
        Income.setBackground(Color.WHITE);
        add(Income);



        JLabel Education = new JLabel("Educational");
        Education.setFont(new Font("raleway", Font.BOLD, 20));
        Education.setBounds(100, 290, 200, 30);
        add(Education);


        JLabel qualification = new JLabel("Qualification");
        qualification.setFont(new Font("raleway", Font.BOLD, 20));
        qualification.setBounds(100, 315, 200, 30);
        add(qualification);

        String Educationalvalues[] = {"Non Graduate","Graduate","Post Graduate","Doctrate","Others",};
        education = new JComboBox(Educationalvalues);
        education.setBounds(300, 310, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);


        JLabel martial = new JLabel("Occupation");
        martial.setFont(new Font("raleway", Font.BOLD, 20));
        martial.setBounds(100, 355, 200, 30);
        add(martial);

        String Occupationvalues[] = {"Salaried","Self Employeed","Bussiness","Student","Retired","Others",};
        occupation = new JComboBox(Occupationvalues);
        occupation.setBounds(300, 355, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);



        JLabel PAN_NUMBER = new JLabel("PAN Number ");
        PAN_NUMBER.setFont(new Font("raleway", Font.BOLD, 20));
        PAN_NUMBER.setBounds(100, 400, 200, 30);
        add(PAN_NUMBER);

        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 400, 400, 30);
        add(pan);

        JLabel Aadhar_Number = new JLabel("Aadhar Number");
        Aadhar_Number.setFont(new Font("raleway", Font.BOLD, 20));
        Aadhar_Number.setBounds(100, 445, 200, 30);
        add(Aadhar_Number);

        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        aadhar.setBounds(300, 445, 400, 30);
        add(aadhar);

        JLabel Seniorcitizen = new JLabel("Senior Citizen");
        Seniorcitizen.setFont(new Font("raleway", Font.BOLD, 20));
        Seniorcitizen.setBounds(100, 490, 200, 30);
        add(Seniorcitizen);

        syes=new JRadioButton("YES");
        syes.setBounds(300,490,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno=new JRadioButton("NO");
        sno.setBounds(450,490,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup Senior_citizen_confirmation=new ButtonGroup();
        Senior_citizen_confirmation.add(syes);
        Senior_citizen_confirmation.add(sno);



        JLabel Account_existense = new JLabel("Existing Account");
        Account_existense.setFont(new Font("raleway", Font.BOLD, 20));
        Account_existense.setBounds(100, 535, 200, 30);
        add(Account_existense);

        eyes=new JRadioButton("YES");
        eyes.setBounds(300,535,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno=new JRadioButton("NO");
        eno.setBounds(450,535,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);


        ButtonGroup Account_confirmation=new ButtonGroup();
        Account_confirmation.add(eyes);
        Account_confirmation.add(eno);


        next = new JButton("next");
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.setFont(new Font("raleway", Font.BOLD, 14));
        next.setBounds(620, 600, 80, 30);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(Color.WHITE);
        setSize(850, 730);
        setLocation(350, 10);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {

        String sreligion = (String)religion.getSelectedItem();
        String scategory = (String)Category.getSelectedItem();
        String sincome = (String)Income.getSelectedItem();
        String seducation = (String)education.getSelectedItem();
        String soccupation = (String)occupation.getSelectedItem();
        String seniorcitizen = null;
        if (syes.isSelected()) {
            seniorcitizen = "YES";
        } else if (sno.isSelected()) {
            seniorcitizen = "NO";
        }

        String existingaccount = null;
        if (eyes.isSelected()) {
            existingaccount = "YES";
        } else if (eno.isSelected()) {
            existingaccount = "NO";
        }

        String span = pan.getText();
        String saadhar = aadhar.getText();
        if(span.equals("") || saadhar.equals("")){
            JOptionPane.showMessageDialog(null,"PAN and Aadhar are required");
            return;
        }

        if(seniorcitizen==null){
            JOptionPane.showMessageDialog(null,"Please select Senior Citizen");
            return;
        }

        if(existingaccount==null){
            JOptionPane.showMessageDialog(null,"Please select Existing Account");
            return;
        }
        if(saadhar.length()!=12){
            JOptionPane.showMessageDialog(null,"Aadhar number must be exactly 12 digits");
            return;
        }

        try{
            Long.parseLong(saadhar);
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,"Aadhar number should contain only digits");
            return;
        }


        try {

            Conn c = new Conn();
            String query = "insert into signuptwo values('" + Formo + "' , '" + sreligion + "', '" + scategory + "' , ' " + sincome + "' , '" + seducation + "' , ' " + soccupation + "', '" + span  + "', '" + saadhar + "', '" + seniorcitizen + "', '" + existingaccount + "')";
            ;c.s.executeUpdate(query);

            setVisible(false);
            new Signupthree(Formo).setVisible(true);

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public static void main(String[] args) {

        new Signuptwo("");
    }
}