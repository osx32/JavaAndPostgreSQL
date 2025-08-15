package org.example;
import javax.swing.text.SimpleAttributeSet;
import java.sql.*;

public class SelectUserTable {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try {
            // Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            Connection connection = DriverManager.getConnection(jdbcUrl, username, password);

            // Create a statement
            Statement statement = connection.createStatement();

            ResultSet rs = statement.executeQuery("SELECT * FROM users2javamultipleinsert;");
            while (rs.next()) {
                System.out.println(
                        "User id: " + rs.getInt("id") +
                                "User name: " + rs.getString("name") +
                                "User surname: " + rs.getString("surname") +
                                "User email: " + rs.getString("email"));
            }
        }
        catch(Exception e){
            System.err.println(e.getMessage());
        }
        System.out.println("Operation done successfully");
    }

}
