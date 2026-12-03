package modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "datos_bancarios")
public class DatosBancarios {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_datos_bancarios")
	private Integer id;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_usuario", nullable = false, unique = true)
	private Usuario usuario;

	@Column(name = "cuenta_corriente", nullable = false, unique = true, length = 34)
	private String cuentaCorriente;

	@Column(name = "banco", nullable = false, length = 100)
	private String banco;

	public DatosBancarios(Integer id, Usuario usuario, String cuentaCorriente, String banco) {
		super();
		this.id = id;
		this.usuario = usuario;
		this.cuentaCorriente = cuentaCorriente;
		this.banco = banco;
	}

	public DatosBancarios() {
		super();

	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getCuentaCorriente() {
		return cuentaCorriente;
	}

	public void setCuentaCorriente(String cuentaCorriente) {
		this.cuentaCorriente = cuentaCorriente;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	@Override
	public String toString() {
		return "DatosBancarios [id=" + id + ", banco=" + banco + "]";
	}

}
