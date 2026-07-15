package br.com.rpires;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.time.Instant;

import org.junit.Test;

import br.com.rpires.dao.multibanco.AuditoriaPostgresDAO;
import br.com.rpires.dao.multibanco.CatalogoMySqlDAO;
import br.com.rpires.dao.multibanco.EventosMongoDAO;
import br.com.rpires.domain.Produto;
import br.com.rpires.domain.Venda;
import br.com.rpires.domain.Venda.Status;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.services.MultiBancoService;

public class MultiBancoServiceTest {

    @Test
    public void registrarProdutoEmBancosExternos() throws DAOException {
        AuditoriaFake auditoria = new AuditoriaFake();
        CatalogoFake catalogo = new CatalogoFake();
        EventosFake eventos = new EventosFake();
        MultiBancoService service = new MultiBancoService(auditoria, catalogo, eventos);

        Produto produto = criarProduto();
        service.registrarProdutoEmBancosExternos(produto);

        assertEquals("A1", catalogo.codigoProduto);
        assertEquals("MYSQL", auditoria.origem);
        assertEquals("SINCRONIZAR_PRODUTO", auditoria.acao);
        assertEquals("PRODUTO_SINCRONIZADO", eventos.tipo);
    }

    @Test
    public void registrarVendaEmBancosExternos() throws DAOException {
        AuditoriaFake auditoria = new AuditoriaFake();
        EventosFake eventos = new EventosFake();
        MultiBancoService service = new MultiBancoService(auditoria, new CatalogoFake(), eventos);

        Venda venda = new Venda();
        venda.setCodigo("V1");
        venda.setDataVenda(Instant.now());
        venda.setStatus(Status.INICIADA);

        service.registrarVendaEmBancosExternos(venda);

        assertEquals("POSTGRES_PRINCIPAL", auditoria.origem);
        assertEquals("VENDA_REGISTRADA", auditoria.acao);
        assertEquals("VENDA_REGISTRADA", eventos.tipo);
        assertEquals("V1", eventos.referencia);
    }

    private Produto criarProduto() {
        Produto produto = new Produto();
        produto.setCodigo("A1");
        produto.setNome("Produto 1");
        produto.setDescricao("Produto teste");
        produto.setValor(BigDecimal.TEN);
        produto.setCategoria("Teste");
        return produto;
    }

    private static class AuditoriaFake extends AuditoriaPostgresDAO {
        private String origem;
        private String acao;

        @Override
        public void registrar(String origem, String acao, String detalhe) {
            this.origem = origem;
            this.acao = acao;
        }
    }

    private static class CatalogoFake extends CatalogoMySqlDAO {
        private String codigoProduto;

        @Override
        public void sincronizarProduto(Produto produto) {
            this.codigoProduto = produto.getCodigo();
        }
    }

    private static class EventosFake extends EventosMongoDAO {
        private String tipo;
        private String referencia;

        @Override
        public void registrarEvento(String tipo, String referencia, String detalhe) {
            this.tipo = tipo;
            this.referencia = referencia;
        }
    }
}
