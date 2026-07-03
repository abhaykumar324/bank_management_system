package bankmanagementsystem;

import java.sql.DriverManager;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/bnakmanagementSystem","root","ABHAY@200");
            s= c.createStatement();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

}