package bankingsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnector {

    public static Connection connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/skybank", "root", "");
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}
