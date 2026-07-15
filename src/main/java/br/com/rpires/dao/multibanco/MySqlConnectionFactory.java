package br.com.rpires.dao.multibanco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class MySqlConnectionFactory {

    private MySqlConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv("MYSQL_DB_URL");
        if (url == null || url.isBlank()) {
            String host = System.getenv().getOrDefault("MYSQL_DB_HOST", "localhost");
            String port = System.getenv().getOrDefault("MYSQL_DB_PORT", "3306");
            String database = System.getenv().getOrDefault("MYSQL_DB_NAME", "vendas_catalogo");
            url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC", host, port, database);
        }

        String user = System.getenv().getOrDefault("MYSQL_DB_USER", "mysql");
        String password = System.getenv().getOrDefault("MYSQL_DB_PASSWORD", "admin");
        return DriverManager.getConnection(url, user, password);
    }
}
