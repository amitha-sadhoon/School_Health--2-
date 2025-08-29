import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // JDBC URL, username and password of MySQL server
    private static final String URL = "jdbc:C:\\ProgramData\\MySQL\\MySQL Server 8.0\\Data\\school";
    private static final String USER = "db_admin";
    private static final String PASSWORD = "Isuru@20109290";

    // Static method to get a connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}