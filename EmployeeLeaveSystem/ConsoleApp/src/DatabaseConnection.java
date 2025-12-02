import java.sql.*;

public class DatabaseConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/leave_system?useSSL=false&serverTimezone=UTC",
                "root",
                "your_password"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
