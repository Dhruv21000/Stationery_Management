import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/stationery_db";
            String user = "root";
            String password = "kishu@21000";

            con = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
        return con;
    }
}
