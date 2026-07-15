package br.com.rpires.dao.multibanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.rpires.domain.Produto;
import br.com.rpires.exceptions.DAOException;

public class CatalogoMySqlDAO {

    public void sincronizarProduto(Produto produto) throws DAOException {
        String sql = """
                INSERT INTO tb_produto_catalogo (codigo, nome, descricao, valor, categoria)
                VALUES (?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                    nome = VALUES(nome),
                    descricao = VALUES(descricao),
                    valor = VALUES(valor),
                    categoria = VALUES(categoria)
                """;

        try (Connection connection = MySqlConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, produto.getCodigo());
            statement.setString(2, produto.getNome());
            statement.setString(3, produto.getDescricao());
            statement.setBigDecimal(4, produto.getValor());
            statement.setString(5, produto.getCategoria());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("ERRO SINCRONIZANDO PRODUTO NO MYSQL ", e);
        }
    }
}
