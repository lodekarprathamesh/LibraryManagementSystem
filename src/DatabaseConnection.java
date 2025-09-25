import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String url = "jdbc:mysql://localhost:3306/library_management_system";
    private static final String userName = "root";
    private static final String password = "PraSql@3305";

    public static Connection getDatabaseConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(url,userName,password);
        return connection;
    }
}
