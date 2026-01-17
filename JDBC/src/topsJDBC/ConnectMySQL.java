package topsJDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectMySQL {

    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useLegacyDatetimeCode=false";
        String user = "root";
        String password = "";   // XAMPP default has no password

        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 3. Check connection
            System.out.println("Connected Successfully!");

            // 4. Close connection
            con.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
