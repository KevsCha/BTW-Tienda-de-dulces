package modelo;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "pais")
public class Pais {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pais")
	private Integer id;

	@Column(name = "nombre", nullable = false, unique = true, length = 60)
	private String nombre;

	// Relaciones inversas opcionales para navegación bidireccional:
	@OneToMany(mappedBy = "pais")
	private List<Usuario> usuarios;

	@OneToMany(mappedBy = "pais")
	private List<Proveedor> proveedores;

	@OneToMany(mappedBy = "pais")
	private List<Producto> productos;

	@OneToMany(mappedBy = "pais")
	private List<Direccion> direcciones;

	public Pais(Integer id, String nombre, String codigo) {
		this.id = id;
		this.nombre = nombre;
	}

	public Pais() {

	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "Pais [id=" + id + ", nombre=" + nombre + "]";
	}

}
