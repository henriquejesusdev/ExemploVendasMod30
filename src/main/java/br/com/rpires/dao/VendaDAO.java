package br.com.rpires.dao;

import br.com.rpires.dao.generic.GenericDAO;
import br.com.rpires.domain.ProdutoQuantidade;
import br.com.rpires.domain.Venda;
import br.com.rpires.domain.Venda.Status;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import jakarta.persistence.EntityManager;

/**
 * @author rodrigo.pires
 */
public class VendaDAO extends GenericDAO<Venda, String> implements IVendaDAO {

	@Override
	public Class<Venda> getTipoClasse() {
		return Venda.class;
	}

	@Override
	public void atualiarDados(Venda entity, Venda entityCadastrado) {
		entityCadastrado.setCodigo(entity.getCodigo());
		entityCadastrado.setStatus(entity.getStatus());
	}

	@Override
	public void excluir(String valor) {
		throw new UnsupportedOperationException("OPERACAO NAO PERMITIDA");
	}

	@Override
	public Boolean cadastrar(Venda entity) throws TipoChaveNaoEncontradaException, DAOException {
		if (entity.getProdutos() != null) {
			for (ProdutoQuantidade prod : entity.getProdutos()) {
				prod.setVenda(entity);
			}
		}
		return super.cadastrar(entity);
	}

	@Override
	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException {
		atualizarStatus(venda, Status.CONCLUIDA);
	}

	@Override
	public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException {
		atualizarStatus(venda, Status.CANCELADA);
	}

	private void atualizarStatus(Venda venda, Status status) throws DAOException {
		EntityManager entityManager = getEntityManager();
		try {
			entityManager.getTransaction().begin();
			Venda vendaCadastrada = entityManager.find(Venda.class, venda.getId());
			if (vendaCadastrada != null) {
				vendaCadastrada.setStatus(status);
			}
			entityManager.getTransaction().commit();
		} catch (Exception e) {
			if (entityManager.getTransaction().isActive()) {
				entityManager.getTransaction().rollback();
			}
			throw new DAOException("ERRO ATUALIZANDO OBJETO ", e);
		} finally {
			entityManager.close();
		}
	}
}
