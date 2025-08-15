package org.example;

import java.sql.*;

public class DropUserTable {
    public static void main(String[] args){
        String jdbcURL = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            //Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            //Establish the connection
            Connection connection = DriverManager.getConnection(jdbcURL,username,password);
            System.out.println("Connected to PostgreSQL database");

            //Create a statement
            Statement statement = connection.createStatement();

            //Drop table
            String deleteSQL = "DROP TABLE users";
            statement.execute(deleteSQL);
            System.out.println("Dropped table users2Java");

            // Close the connection
            connection.close();
            System.out.println("Connection closed.");
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }
}
