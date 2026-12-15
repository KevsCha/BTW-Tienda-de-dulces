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

	

	public Pais(Integer id, String nombre, List<Usuario> usuarios, List<Proveedor> proveedores,
			List<Producto> productos, List<Direccion> direcciones) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.usuarios = usuarios;
		this.proveedores = proveedores;
		this.productos = productos;
		this.direcciones = direcciones;
	}

	public Pais() {	}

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

	public List<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public List<Proveedor> getProveedores() {
		return proveedores;
	}

	public void setProveedores(List<Proveedor> proveedores) {
		this.proveedores = proveedores;
	}

	public List<Producto> getProductos() {
		return productos;
	}

	public void setProductos(List<Producto> productos) {
		this.productos = productos;
	}

	public List<Direccion> getDirecciones() {
		return direcciones;
	}

	public void setDirecciones(List<Direccion> direcciones) {
		this.direcciones = direcciones;
	}

	@Override
	public String toString() {
		return "Pais [id=" + id + ", nombre=" + nombre + "]";
	}

}
