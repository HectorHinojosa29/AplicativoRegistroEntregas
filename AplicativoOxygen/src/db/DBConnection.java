package db;
import java.sql.*;

public class DBConnection {
	private static final String URL  = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PASS = System.getenv("DB_PASS");

    public static void main(String[] args) {
        System.out.println("Prueba de conexión OxygenDB");
        try (Connection cn = DriverManager.getConnection(URL, USER, PASS);
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery("SELECT DATABASE() db, VERSION() ver, NOW() ahora")) {

            if (rs.next()) {
                System.out.println("Conectado");
                System.out.println("Base     : " + rs.getString("db"));
                System.out.println("MySQL ver: " + rs.getString("ver"));
                System.out.println("Hora     : " + rs.getString("ahora"));
            }
        } catch (SQLException e) {
            System.out.println("ERROR de conexión: " + e.getMessage());
        }
        
    }
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
      }
}

