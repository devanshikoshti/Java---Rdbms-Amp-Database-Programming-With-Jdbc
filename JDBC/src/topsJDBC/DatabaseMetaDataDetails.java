package topsJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

public class DatabaseMetaDataDetails {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Get DatabaseMetaData
            DatabaseMetaData dbmd = con.getMetaData();

            // Display database name and version
            System.out.println("Database Name: " + dbmd.getDatabaseProductName());
            System.out.println("Database Version: " + dbmd.getDatabaseProductVersion());

            // Display supported SQL features
            System.out.println("Supports Transactions: " + dbmd.supportsTransactions());
            System.out.println("Supports Stored Procedures: " + dbmd.supportsStoredProcedures());
            System.out.println("Supports Batch Updates: " + dbmd.supportsBatchUpdates());

            // Display list of tables
            System.out.println("\nTables in the Database:");
            ResultSet rs = dbmd.getTables(null, null, "%", new String[]{"TABLE"});
            while (rs.next()) {
                System.out.println(rs.getString("TABLE_NAME"));
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
