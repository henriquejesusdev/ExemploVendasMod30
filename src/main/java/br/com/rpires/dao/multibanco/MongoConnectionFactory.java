package br.com.rpires.dao.multibanco;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public final class MongoConnectionFactory {

    private static final MongoClient CLIENT = MongoClients.create(getConnectionString());

    private MongoConnectionFactory() {
    }

    public static MongoDatabase getDatabase() {
        String database = System.getenv().getOrDefault("MONGO_DB_NAME", "vendas_eventos");
        return CLIENT.getDatabase(database);
    }

    private static String getConnectionString() {
        String uri = System.getenv("MONGO_DB_URI");
        if (uri != null && !uri.isBlank()) {
            return uri;
        }

        String host = System.getenv().getOrDefault("MONGO_DB_HOST", "localhost");
        String port = System.getenv().getOrDefault("MONGO_DB_PORT", "27017");
        String user = System.getenv().getOrDefault("MONGO_DB_USER", "mongo");
        String password = System.getenv().getOrDefault("MONGO_DB_PASSWORD", "admin");
        return String.format("mongodb://%s:%s@%s:%s/?authSource=admin", user, password, host, port);
    }
}
