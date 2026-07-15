package br.com.rpires.services;

import br.com.rpires.dao.multibanco.AuditoriaPostgresDAO;
import br.com.rpires.dao.multibanco.CatalogoMySqlDAO;
import br.com.rpires.dao.multibanco.EventosMongoDAO;
import br.com.rpires.domain.Produto;
import br.com.rpires.domain.Venda;
import br.com.rpires.exceptions.DAOException;

public class MultiBancoService {

    private final AuditoriaPostgresDAO auditoriaPostgresDAO;
    private final CatalogoMySqlDAO catalogoMySqlDAO;
    private final EventosMongoDAO eventosMongoDAO;

    public MultiBancoService() {
        this(new AuditoriaPostgresDAO(), new CatalogoMySqlDAO(), new EventosMongoDAO());
    }

    public MultiBancoService(AuditoriaPostgresDAO auditoriaPostgresDAO,
                             CatalogoMySqlDAO catalogoMySqlDAO,
                             EventosMongoDAO eventosMongoDAO) {
        this.auditoriaPostgresDAO = auditoriaPostgresDAO;
        this.catalogoMySqlDAO = catalogoMySqlDAO;
        this.eventosMongoDAO = eventosMongoDAO;
    }

    public void registrarProdutoEmBancosExternos(Produto produto) throws DAOException {
        catalogoMySqlDAO.sincronizarProduto(produto);
        auditoriaPostgresDAO.registrar("MYSQL", "SINCRONIZAR_PRODUTO", produto.getCodigo());
        eventosMongoDAO.registrarEvento("PRODUTO_SINCRONIZADO", produto.getCodigo(), produto.getNome());
    }

    public void registrarVendaEmBancosExternos(Venda venda) throws DAOException {
        auditoriaPostgresDAO.registrar("POSTGRES_PRINCIPAL", "VENDA_REGISTRADA", venda.getCodigo());
        eventosMongoDAO.registrarEvento("VENDA_REGISTRADA", venda.getCodigo(), venda.getStatus().name());
    }
}
