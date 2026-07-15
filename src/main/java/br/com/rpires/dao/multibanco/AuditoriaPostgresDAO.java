package br.com.rpires.dao.multibanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.Instant;

import br.com.rpires.exceptions.DAOException;

public class AuditoriaPostgresDAO {

    public void registrar(String origem, String acao, String detalhe) throws DAOException {
        String sql = "INSERT INTO tb_auditoria (origem, acao, detalhe, data_evento) VALUES (?, ?, ?, ?)";

        try (Connection connection = AuditoriaPostgresConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, origem);
            statement.setString(2, acao);
            statement.setString(3, detalhe);
            statement.setObject(4, Instant.now());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("ERRO REGISTRANDO AUDITORIA NO POSTGRES SECUNDARIO ", e);
        }
    }
}
