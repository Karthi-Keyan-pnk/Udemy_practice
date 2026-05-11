import java.net.ConnectException;
import java.sql.*;

class Main {
    public static void main(String[] args) {

        Connection connection = null;
        Statement statement = null;

        try {
             connection = Jdbc.getConnection();
             statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("SELECT * FROM student");

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                System.out.println(id + " " + name + " " + age);
            }
        }

        catch (SQLException e) {
            e.printStackTrace();
        }

        finally {
            try
            {
                Jdbc.closeConnection(connection, statement);
            }
            catch (SQLException e)
            {
                e.printStackTrace();
            }
        }
    }
}
