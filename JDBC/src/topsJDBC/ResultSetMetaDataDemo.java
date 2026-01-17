package topsJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class ResultSetMetaDataDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Execute SELECT query
            String query = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            // Get ResultSetMetaData
            ResultSetMetaData rsmd = rs.getMetaData();

            // Get column count
            int columnCount = rsmd.getColumnCount();
            System.out.println("Total Columns: " + columnCount);

            // Display column details
            System.out.println("Column Details:");
            for (int i = 1; i <= columnCount; i++) {
                System.out.println(
                        "Column " + i +
                        ": Name = " + rsmd.getColumnName(i) +
                        ", Type = " + rsmd.getColumnTypeName(i)
                );
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
