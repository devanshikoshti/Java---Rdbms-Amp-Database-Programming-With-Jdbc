package topsJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CRUDOperations {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);

            /* INSERT operation */
            String insertQuery = "INSERT INTO student VALUES (?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insertQuery);
            psInsert.setInt(1, 1);
            psInsert.setString(2, "Devanshi");
            psInsert.setInt(3, 20);
            psInsert.executeUpdate();
            System.out.println("Record inserted successfully.");

            /* UPDATE operation */
            String updateQuery = "UPDATE student SET age = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setInt(1, 21);
            psUpdate.setInt(2, 1);
            psUpdate.executeUpdate();
            System.out.println("Record updated successfully.");

            /* SELECT operation */
            String selectQuery = "SELECT * FROM student";
            PreparedStatement psSelect = con.prepareStatement(selectQuery);
            ResultSet rs = psSelect.executeQuery();

            System.out.println("Student Records:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("age")
                );
            }

            /* DELETE operation */
            String deleteQuery = "DELETE FROM student WHERE id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
            psDelete.setInt(1, 1);
            psDelete.executeUpdate();
            System.out.println("Record deleted successfully.");

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
