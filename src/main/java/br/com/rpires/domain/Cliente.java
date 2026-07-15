/**
 * 
 */
package br.com.rpires.domain;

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
@Tabela("TB_CLIENTE")
@Entity
@Table(name = "TB_CLIENTE")
public class Cliente implements Persistente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq")
	@SequenceGenerator(name = "cliente_seq", sequenceName = "sq_cliente", allocationSize = 1)
	@Column(name = "id")
	@ColunaTabela(dbName = "id", setJavaName = "setId")
	private Long id;
	
	@Column(name = "nome", nullable = false, length = 50)
	@ColunaTabela(dbName = "nome", setJavaName = "setNome")
	private String nome;
	
	@Column(name = "cpf", nullable = false, unique = true)
	@TipoChave("getCpf")
	@ColunaTabela(dbName = "cpf", setJavaName = "setCpf")
    private Long cpf;
    
	@Column(name = "tel", nullable = false)
	@ColunaTabela(dbName = "tel", setJavaName = "setTel")
    private Long tel;

	@Column(name = "email", nullable = false, length = 100)
	@ColunaTabela(dbName = "email", setJavaName = "setEmail")
    private String email;
    
	@Column(name = "endereco", nullable = false, length = 50)
	@ColunaTabela(dbName = "endereco", setJavaName = "setEnd")
    private String end;
    
	@Column(name = "numero", nullable = false)
	@ColunaTabela(dbName = "numero", setJavaName = "setNumero")
    private Integer numero;
    
	@Column(name = "cidade", nullable = false, length = 50)
	@ColunaTabela(dbName = "cidade", setJavaName = "setCidade")
    private String cidade;
    
	@Column(name = "estado", nullable = false, length = 50)
	@ColunaTabela(dbName = "estado", setJavaName = "setEstado")
    private String estado;
    
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Long getCpf() {
		return cpf;
	}
	public void setCpf(Long cpf) {
		this.cpf = cpf;
	}
	public Long getTel() {
		return tel;
	}
	public void setTel(Long tel) {
		this.tel = tel;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEnd() {
		return end;
	}
	public void setEnd(String end) {
		this.end = end;
	}
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	

	

}
