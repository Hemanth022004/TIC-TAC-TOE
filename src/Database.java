import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class Database {
    private static Connection getConnection() throws Exception {
        Properties props = new Properties();

        // Load config.properties from classpath
        InputStream input = Database.class.getClassLoader().getResourceAsStream("config.properties");
        if (input == null) {
            throw new RuntimeException("config.properties not found in classpath");
        }

        props.load(input);

        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        return DriverManager.getConnection(url, user, password);
    }

    public static void saveResult(String player, String opponent, String result) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO game_results (player_name, opponent_name, result) VALUES (?, ?, ?)";
            var stmt = conn.prepareStatement(sql);
            stmt.setString(1, player);
            stmt.setString(2, opponent);
            stmt.setString(3, result);
            stmt.executeUpdate();
            System.out.println("Game result saved to database.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
