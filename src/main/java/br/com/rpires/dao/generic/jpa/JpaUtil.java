package br.com.rpires.dao.generic.jpa;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JpaUtil {

    private static final EntityManagerFactory ENTITY_MANAGER_FACTORY = criarEntityManagerFactory();

    private JpaUtil() {
    }

    public static EntityManager getEntityManager() {
        return ENTITY_MANAGER_FACTORY.createEntityManager();
    }

    private static EntityManagerFactory criarEntityManagerFactory() {
        Map<String, String> propriedades = new HashMap<>();
        propriedades.put("jakarta.persistence.jdbc.url", getJdbcUrl());
        propriedades.put("jakarta.persistence.jdbc.user", System.getenv().getOrDefault("DB_USER", "postgres"));
        propriedades.put("jakarta.persistence.jdbc.password", System.getenv().getOrDefault("DB_PASSWORD", "admin"));
        return Persistence.createEntityManagerFactory("exemploVendasPU", propriedades);
    }

    private static String getJdbcUrl() {
        String url = System.getenv("DB_URL");
        if (url != null && !url.isBlank()) {
            return url;
        }

        String host = System.getenv().getOrDefault("DB_HOST", "localhost");
        String port = System.getenv().getOrDefault("DB_PORT", "15432");
        String database = System.getenv().getOrDefault("DB_NAME", "vendas_online_2");
        return String.format("jdbc:postgresql://%s:%s/%s", host, port, database);
    }
}
