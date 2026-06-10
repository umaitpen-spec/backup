import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/marupadi26",
                "devuser",
                "StrongPassword123!"
        );
        System.out.println("Connected!");
    }
}
