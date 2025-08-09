package bankingsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {

    public static Connection connectDB(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/bankingsystem", "root", "");
        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
            return null;
        }
    }
}
