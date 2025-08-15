package org.example;
import java.sql.*;

public class FindDuplicateUserTable {
public static void main(String[] args){
        String jdbcUrl = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            // Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            Connection connection = DriverManager.getConnection(jdbcUrl,username,password);

            // Create a statement
            Statement statement = connection.createStatement();

            // Find duplicate
            String findDuplicate = "SELECT name, COUNT(name) FROM users2javamultipleinsert GROUP BY name HAVING COUNT(name) > 1";

            // Retrieve data from the table
            ResultSet resultSet = statement.executeQuery(findDuplicate);

            while(resultSet.next()){
                System.out.println("Name: " + resultSet.getString("name"));
            }

            // Close the connection
            connection.close();
            System.out.println("Connection closed");
        }

        catch(Exception e){
            e.printStackTrace();
        }
    }
}

