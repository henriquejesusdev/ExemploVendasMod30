/**
 * 
 */
package br.com.rpires.domain;

import java.math.BigDecimal;

import anotacao.ColunaTabela;
import anotacao.Tabela;
import anotacao.TipoChave;
import br.com.rpires.dao.Persistente;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * @author rodrigo.pires
 *
 */
@Tabela("TB_PRODUTO")
@Entity
@Table(name = "TB_PRODUTO")
public class Produto implements Persistente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "produto_seq")
	@SequenceGenerator(name = "produto_seq", sequenceName = "sq_produto", allocationSize = 1)
	@Column(name = "id")
	@ColunaTabela(dbName = "id", setJavaName = "setId")
	private Long id;

	@Column(name = "codigo", nullable = false, unique = true, length = 10)
	@TipoChave("getCodigo")
	@ColunaTabela(dbName = "codigo", setJavaName = "setCodigo")
	private String codigo;
	
	@Column(name = "nome", nullable = false, length = 50)
	@ColunaTabela(dbName = "nome", setJavaName = "setNome")
	private String nome;
	
	@Column(name = "descricao", nullable = false, length = 100)
	@ColunaTabela(dbName = "descricao", setJavaName = "setDescricao")
	private String descricao;
	
	@Column(name = "valor", nullable = false, precision = 10, scale = 2)
	@ColunaTabela(dbName = "valor", setJavaName = "setValor")
	private BigDecimal valor;

	@Column(name = "categoria", nullable = false, length = 50)
	@ColunaTabela(dbName = "categoria", setJavaName = "setCategoria")
	private String categoria;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
}
