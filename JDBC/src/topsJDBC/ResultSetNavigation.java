	package topsJDBC;
	
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.Statement;
	import java.sql.ResultSet;
	
	public class ResultSetNavigation {
	
	    public static void main(String[] args) {
	
	        String url = "jdbc:mysql://localhost:3306/testdb";
	        String username = "root";
	        String password = "";
	
	        try {
	            // Load JDBC Driver
	            Class.forName("com.mysql.cj.jdbc.Driver");
	
	            // Establish Connection
	            Connection con = DriverManager.getConnection(url, username, password);
	
	            // Create Statement with scrollable ResultSet
	            Statement stmt = con.createStatement(
	                    ResultSet.TYPE_SCROLL_INSENSITIVE,
	                    ResultSet.CONCUR_READ_ONLY
	            );
	
	            // Execute SELECT query
	            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
	
	            // Move to first record
	            rs.first();
	            System.out.println("First Record: " +
	                    rs.getInt("id") + " " +
	                    rs.getString("name") + " " +
	                    rs.getInt("age"));
	
	            // Move to last record
	            rs.last();
	            System.out.println("Last Record: " +
	                    rs.getInt("id") + " " +
	                    rs.getString("name") + " " +
	                    rs.getInt("age"));
	
	            // Move to previous record
	            rs.previous();
	            System.out.println("Previous Record: " +
	                    rs.getInt("id") + " " +
	                    rs.getString("name") + " " +
	                    rs.getInt("age"));
	
	            // Move forward using next()
	            rs.next();
	            System.out.println("Next Record: " +
	                    rs.getInt("id") + " " +
	                    rs.getString("name") + " " +
	                    rs.getInt("age"));
	
	            // Close connection
	            con.close();
	
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
