package br.com.rpires.dao.multibanco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class AuditoriaPostgresConnectionFactory {

    private AuditoriaPostgresConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv("AUDIT_DB_URL");
        if (url == null || url.isBlank()) {
            String host = System.getenv().getOrDefault("AUDIT_DB_HOST", "localhost");
            String port = System.getenv().getOrDefault("AUDIT_DB_PORT", "25432");
            String database = System.getenv().getOrDefault("AUDIT_DB_NAME", "vendas_auditoria");
            url = String.format("jdbc:postgresql://%s:%s/%s", host, port, database);
        }

        String user = System.getenv().getOrDefault("AUDIT_DB_USER", "postgres");
        String password = System.getenv().getOrDefault("AUDIT_DB_PASSWORD", "admin");
        return DriverManager.getConnection(url, user, password);
    }
}
