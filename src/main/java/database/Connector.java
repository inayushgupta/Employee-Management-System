package database;
import java.sql.*;
import io.github.cdimascio.dotenv.Dotenv;

public class Connector {

    static Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    private static final String url = dotenv.get("DB_URL");
    private static final String user = dotenv.get("DB_USER");
    private static final String password = dotenv.get("DB_PASSWORD");

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(url, user, password);
        }
        catch (Exception e)
        {
            System.out.println("Connection to db failed!");
            e.printStackTrace();
            return null;
        }
    }
}
