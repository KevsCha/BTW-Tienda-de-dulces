package modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "direccion")
public class Direccion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_direccion")
	private Integer id;

	@Column(name = "calle", nullable = false, length = 200)
	private String calle;

	@Column(name = "ciudad", length = 100)
	private String ciudad;

	@Column(name = "codigo_postal", length = 15)
	private String codPostal;

	@Column(name = "provincia", length = 100)
	private String provincia;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_pais")
	private Pais pais;

	public Direccion(Integer id, String calle, String ciudad, String codPostal, String provincia, Pais pais) {
		super();
		this.id = id;
		this.calle = calle;
		this.ciudad = ciudad;
		this.codPostal = codPostal;
		this.provincia = provincia;
		this.pais = pais;
	}

	public Direccion() {
		super();

	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getCodPostal() {
		return codPostal;
	}

	public void setCodPostal(String codPostal) {
		this.codPostal = codPostal;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	@Override
	public String toString() {
		return "Direccion [id=" + id + ", calle=" + calle + ", ciudad=" + ciudad + ", codPostal=" + codPostal
				+ ", provincia=" + provincia + ", pais=" + pais + "]";
	}

}
