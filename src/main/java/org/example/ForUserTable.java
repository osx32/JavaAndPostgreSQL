package org.example;

import java.sql.*;

public class ForUserTable {
    public static void main(String[] args){
        String jdbcURL = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            // Load the PostgreSQL JBC driver
            Class.forName("org.postgresql.Driver");

            //Establish the connection
            Connection connection = DriverManager.getConnection(jdbcURL, username, password);
            System.out.println("Connected to PostgreSQL database.");

            // Create a statement
            Statement statement = connection.createStatement();

            //Create a table if not exists
            String createTableSQL = "CREATE TABLE IF NOT EXISTS users2Java (id SERIAL PRIMARY KEY, name VARCHAR(50), email VARCHAR(50))";
            statement.execute(createTableSQL);
            System.out.println("Table 'users2Java' created!");

            //Insert a row into the table
            String insertSQL = "INSERT INTO users2Java (name, email) VALUES ('John Doe Maximus', 'john.doe@example2.com')";
            statement.executeUpdate(insertSQL);
            System.out.println("Inserted data into 'users2Java'");

            //Retrieve data from the table
            String selectedSQL = "SELECT * FROM users2Java";
            ResultSet resultSet = statement.executeQuery(selectedSQL);

            while (resultSet.next()){
                System.out.println(
                        "User ID: " + resultSet.getInt("id")
                        + ", Name: "
                        + resultSet.getString("name")
                        + ", Email: "
                        + resultSet.getString("email"));
            };

            //Close the connection
            connection.close();
            System.out.println("Connection closed");
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }

}