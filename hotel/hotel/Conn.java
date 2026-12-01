package hotel;

import java.sql.*;

public class Conn {
    public Connection con;
    public Statement stmt;
    


    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "YOUR_MYSQL_PASSWORD");
            stmt=con.createStatement();
            System.out.println("Connection successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new Conn();
    }


}

