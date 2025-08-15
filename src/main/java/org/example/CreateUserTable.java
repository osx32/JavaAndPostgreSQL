package org.example;

import java.sql.*;

public class CreateUserTable {
    public static void main(String[] args) {
        String jdbcURL = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            //Load the PosgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            Connection connection = DriverManager.getConnection(jdbcURL, username, password);
            System.out.println("Connected to PostgreSQL database");

            // Create a statement
            Statement statement = connection.createStatement();

            //Create a table is not exists
            String createTableSQL = "CREATE TABLE IF NOT EXISTS users1Java(id SERIAL PRIMARY KEY, name VARCHAR(50), email VARCHAR(50))";
            statement.execute(createTableSQL);
            System.out.println("Table 'users1Java' created");

            //Retrieve data from the table
            String selectSQL = "SELECT * FROM users1Java";
            ResultSet resultSet = statement.executeQuery(selectSQL);

            while(resultSet.next()){
                System.out.println("User ID: " + resultSet.getInt("id")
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
