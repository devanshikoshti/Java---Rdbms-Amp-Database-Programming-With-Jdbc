package topsJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class StatementCRUD {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Create Statement
            Statement stmt = con.createStatement();

            // INSERT operation
            String insertQuery = "INSERT INTO student VALUES (1, 'Devanshi', 20)";
            stmt.executeUpdate(insertQuery);

            // UPDATE operation
            String updateQuery = "UPDATE student SET age = 21 WHERE id = 1";
            stmt.executeUpdate(updateQuery);

            // SELECT operation
            String selectQuery = "SELECT * FROM student";
            ResultSet rs = stmt.executeQuery(selectQuery);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("age")
                );
            }

            // DELETE operation
            String deleteQuery = "DELETE FROM student WHERE id = 1";
            stmt.executeUpdate(deleteQuery);

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
