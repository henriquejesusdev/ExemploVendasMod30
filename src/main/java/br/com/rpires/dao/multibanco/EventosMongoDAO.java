package br.com.rpires.dao.multibanco;

import java.time.Instant;

import org.bson.Document;

public class EventosMongoDAO {

    public void registrarEvento(String tipo, String referencia, String detalhe) {
        Document documento = new Document("tipo", tipo)
                .append("referencia", referencia)
                .append("detalhe", detalhe)
                .append("dataEvento", Instant.now().toString());

        MongoConnectionFactory.getDatabase()
                .getCollection("eventos")
                .insertOne(documento);
    }
}
