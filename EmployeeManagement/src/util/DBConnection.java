package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static volatile DBConnection instance;
    private static final String URL = "jdbc:mysql://localhost:3306/marupadi26";
    private static final String user = "devuser";
    private static final String password = "StrongPassword123!";
    private DBConnection()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            throw new RuntimeException(e);
        }
    }
    public static Connection getConnect() throws SQLException
    {
        Connection conn = DriverManager.getConnection(URL,user,password);
        return conn;
    }
}
