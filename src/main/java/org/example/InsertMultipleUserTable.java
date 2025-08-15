package org.example;
import java.sql.*;


public class InsertMultipleUserTable {
    public static void main(String[] args){
        String jdbcURL = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        try{
            // Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            Connection connection = DriverManager.getConnection(jdbcURL,username,password);
            System.out.println("Connected to PostgreSQL database");

            // Create a statement
            Statement statement = connection.createStatement();

            // Create a table if not exists
            String createTableSQL = "CREATE TABLE IF NOT EXISTS users2JavaMultipleInsert(id SERIAL PRIMARY KEY, name VARCHAR(50), surname VARCHAR(50), email VARCHAR(50))";
            statement.execute(createTableSQL);
            System.out.println("Table 'users2JavaMultipleInsert' is created!'");

            //Insert a row into the table
            String insertSQL = "INSERT INTO users2JavaMultipleInsert(name, surname, email) " +
                    "VALUES" +
                    "('Adem', 'Küçük', 'ademkücük@gmail.com')," +
                    "('Fırat', 'Çolak', 'firat24@gmail.com')," +
                    "('Mert', 'Derder', 'mertderd45@gmail.com')";
            statement.executeUpdate(insertSQL);
            System.out.println("Inserted data into 'users2JavaMultipleInsert' table");

            // Retrieve data from the table
            String selectSQL = "SELECT * FROM users2JavaMultipleInsert";
            ResultSet resultSet = statement.executeQuery(selectSQL);

            while (resultSet.next()){
                System.out.println(
                        "User ID: " + resultSet.getInt("id")
                        + ", Name: "
                        + resultSet.getString("name")
                        + ", Surname: "
                        + resultSet.getString("surname")
                        + ", Email: "
                        + resultSet.getString("email"));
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
