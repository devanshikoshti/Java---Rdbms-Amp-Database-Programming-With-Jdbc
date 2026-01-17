package topsJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class SpecificTableMetaData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);

            // SELECT query for specific table
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            // Get ResultSetMetaData
            ResultSetMetaData rsmd = rs.getMetaData();

            // Display column count
            int columnCount = rsmd.getColumnCount();
            System.out.println("Table Name: student");
            System.out.println("Total Columns: " + columnCount);

            // Display column metadata
            for (int i = 1; i <= columnCount; i++) {
                System.out.println(
                        "Column " + i +
                        " | Name: " + rsmd.getColumnName(i) +
                        " | Type: " + rsmd.getColumnTypeName(i)
                );
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
