import java.sql.*;

public class Jdbc {
    static{
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/studentdb";
        String user = "postgres";
        String password = "admin@123";
        return DriverManager.getConnection(url, user, password);
    }
    public static void closeConnection(Connection connection, Statement statement) throws SQLException {
        connection.close();
        statement.close();
    }
}
