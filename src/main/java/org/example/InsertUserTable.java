package org.example;
import java.sql.*;

public class InsertUserTable {
    public static void main(String[] args) {
        String jdbcURL = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            // Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            Connection connection = DriverManager.getConnection(jdbcURL, username, password);
            System.out.println("Connected to PostgreSQL database");

            // Create a statement
            Statement statement = connection.createStatement();

            // Insert a row into the table
            String insertSQL = "INSERT INTO users1Java (name, email) VALUES ('Kaan Coban', 'abcd32@gmail.com')";
            statement.executeUpdate(insertSQL);
            System.out.println("Inserted data into 'users1Java' table");

            // Retrieve data from the table
            String selectSQL = "SELECT * FROM users1Java";
            ResultSet resultSet = statement.executeQuery(selectSQL);

            while (resultSet.next()){
                System.out.println(
                        "User ID:" + resultSet.getInt("id")
                        + ", Name: "
                        + resultSet.getString("name")
                        + ", Email: "
                        + resultSet.getString("email"));
            }

            // Close the connection
            connection.close();
            System.out.println("Connection closed");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
