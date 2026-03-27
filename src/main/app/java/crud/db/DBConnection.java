package main.app.java.crud.db;
import java.sql.*;

public class DBConnection {
    public static void main(String[] args) {



        try {
            String url = "jdbc:mysql://cs.neiu.edu:3306/ggheata?serverTimezone=UTC&";
            url += "user=ggheata&password=693753_CS315_ggh";

            Connection conn = DriverManager.getConnection(url);

            Statement stmt = conn.createStatement();


        } catch (SQLException e)  {
            e.printStackTrace();
        }
    }
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://cs.neiu.edu:3306/ggheata?serverTimezone=UTC&";
        url += "user=ggheata&password=693753_CS315_ggh";
        Connection conn = DriverManager.getConnection(url);
        return conn;
    }
}
