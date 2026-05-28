import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {

        try {

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect Database
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/inventory_db",
                    "root",
                    "sivanathi811"
            );

            // Success Message
            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {

            // Error Message
            System.out.println("Database Connection Failed!");
            System.out.println(e);
        }

        return con;
    }
}