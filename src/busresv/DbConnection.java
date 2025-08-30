package busresv;

import java.sql.*;

public class DbConnection {
    private static final String url = "jdbc:mysql://localhost:3306/busresv?useSSL=false&serverTimezone=UTC";
    private static final String userName = "root";
    private static final String passWord = "Sakthisrinivas@2705"; // <-- confirm this

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, userName, passWord);
    }
}
