package HotelManagementSystem;

import java.sql.*;

public class DBConnection {

    Connection connection;
    Statement statement;

    public DBConnection() {
        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish connection
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotelmanagementsystem",
                    "root",
                    "rahul123"
            );

            // 3. Create statement for queries
            statement = connection.createStatement();

            System.out.println("✅ Database Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Test connection
    public static void main(String[] args) {
        new DBConnection();
    }
}
