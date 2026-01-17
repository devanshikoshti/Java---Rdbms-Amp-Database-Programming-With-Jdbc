package topsJDBC;

import java.sql.*;

public class ShortJDBCDemo {
    public static void main(String[] args) {
        // FIRST connect without database name to create it
        String urlWithoutDB = "jdbc:mysql://localhost:3306/";
        String urlWithDB = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "";
        
        // Load MySQL driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
            return;
        }
        
        try {
            // Step 1: Connect without database to create it
            Connection conn = DriverManager.getConnection(urlWithoutDB, user, password);
            Statement stmt = conn.createStatement();
            
            // Create database if not exists
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS testdb");
            System.out.println("Database 'testdb' checked/created");
            
            // Close and reconnect to the database
            stmt.close();
            conn.close();
            
            // Step 2: Now connect to testdb
            conn = DriverManager.getConnection(urlWithDB, user, password);
            System.out.println("Connected to database!");
            
            // Create table if not exists
            stmt = conn.createStatement();
            String createTable = "CREATE TABLE IF NOT EXISTS students (" +
                                "id INT PRIMARY KEY, " +
                                "name VARCHAR(50), " +
                                "age INT, " +
                                "grade VARCHAR(2))";
            stmt.executeUpdate(createTable);
            System.out.println("Table 'students' checked/created");
            
            // 1. INSERT
            String insertSQL = "INSERT INTO students VALUES (101, 'John', 21, 'A')";
            stmt.executeUpdate(insertSQL);
            System.out.println("Record inserted!");
            
            // 2. UPDATE
            String updateSQL = "UPDATE students SET grade='B' WHERE id=101";
            stmt.executeUpdate(updateSQL);
            System.out.println("Record updated!");
            
            // 3. SELECT with condition
            String selectSQL = "SELECT * FROM students WHERE grade='B'";
            ResultSet rs = stmt.executeQuery(selectSQL);
            while(rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                 ", Name: " + rs.getString("name") +
                                 ", Age: " + rs.getInt("age") +
                                 ", Grade: " + rs.getString("grade"));
            }
            
            // 4. Show all records
            System.out.println("\nAll students:");
            rs = stmt.executeQuery("SELECT * FROM students");
            while(rs.next()) {
                System.out.println(rs.getInt("id") + " | " + 
                                 rs.getString("name") + " | " + 
                                 rs.getInt("age") + " | " + 
                                 rs.getString("grade"));
            }
            
            // Close resources
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}