package org.example;
import java.sql.*;

public class DeleteDuplicateUserTable {
    public static void main(String[] args){
        String jdbcURL = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            // Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            Connection connection = DriverManager.getConnection(jdbcURL,username,password);

            // Create a statement
            Statement statement = connection.createStatement();

            // Delete duplicate
            String deleteDuplicate = "DELETE FROM users2javamultipleinsert a USING users2javamultipleinsert b WHERE a.ctid < b.ctid AND a.name = b.name";

            //Execute SQL line
            statement.executeQuery(deleteDuplicate);


            //Close the connection
            connection.close();
            System.out.println("Connection closed");
        }

        catch(Exception e){
            e.printStackTrace();
        }
    }
}
