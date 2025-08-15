package org.example;
import java.sql.*;

public class UpdateUserTable {
    public static void main(String[] args){
        String jdbcUrl = "jdbc:postgresql://localhost:5432/postgres";
        String username = "postgres";
        String password = "mysecretpassword";

        Connection c = null;
        Statement stmt = null;
        try{
            Class.forName("org.postgresql.Driver");
            c = DriverManager.getConnection(jdbcUrl,username,password);
            c.setAutoCommit(false);
            System.out.println("Opened database successfully");

            stmt = c.createStatement();
            String sql = "UPDATE users2javamultipleinsert SET surname = 'Biçer' WHERE email = 'firat24@gmail.com'";
            stmt.executeUpdate(sql);
            c.commit();

            ResultSet rs = stmt.executeQuery("SELECT * FROM users2javamultipleinsert");
            while(rs.next()){
                System.out.println(
                        "User id: " + rs.getInt("id") +
                        "User name: " + rs.getString("name") +
                        "User surname: " + rs.getString("surname") +
                        "User email: " + rs.getString("email"));
            }

            rs.close();
            stmt.close();
        }
        catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
}
