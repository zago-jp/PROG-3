import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public static Connection conectar() throws SQLException {
        String url = System.getenv().getOrDefault("BIBLIOTECA_DB_URL",
                "jdbc:mysql://localhost:3306/biblioteca");
        String usuario = System.getenv("BIBLIOTECA_DB_USER");
        String senha = System.getenv("BIBLIOTECA_DB_PASSWORD");
        if (usuario == null || usuario.trim().isEmpty() || senha == null) {
            throw new SQLException("Defina BIBLIOTECA_DB_USER e BIBLIOTECA_DB_PASSWORD no terminal.");
        }
        return DriverManager.getConnection(url, usuario, senha);
    }
}
