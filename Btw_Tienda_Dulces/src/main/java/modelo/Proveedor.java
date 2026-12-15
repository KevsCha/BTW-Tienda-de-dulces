package modelo;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "proveedor")
public class Proveedor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_proveedor")
	private Integer id;

	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;

	@Column(name = "codigo_postal", nullable = false, length = 15)
	private String codPostal;

	@Column(name = "descripcion", length = 500)
	private String descripcion;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_pais", nullable = false)
	private Pais pais;

	@OneToMany(mappedBy = "proveedor")
	private List<Producto> productos;

	@OneToMany(mappedBy = "proveedor")
	private List<DetallePedidoProveedor> detallesPedidoProveedor;

	public Proveedor(Integer id, String nombre, String codPostal, String descripcion, Pais pais,
			List<Producto> productos, List<DetallePedidoProveedor> detallesPedidoProveedor) {
		this.id = id;
		this.nombre = nombre;
		this.codPostal = codPostal;
		this.descripcion = descripcion;
		this.pais = pais;
		this.productos = productos;
		this.detallesPedidoProveedor = detallesPedidoProveedor;
	}

	public Proveedor() {	}

	public List<Producto> getProductos() {
		return productos;
	}

	public void setProductos(List<Producto> productos) {
		this.productos = productos;
	}

	public List<DetallePedidoProveedor> getDetallesPedidoProveedor() {
		return detallesPedidoProveedor;
	}

	public void setDetallesPedidoProveedor(List<DetallePedidoProveedor> detallesPedidoProveedor) {
		this.detallesPedidoProveedor = detallesPedidoProveedor;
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

	public String getCodPostal() {
		return codPostal;
	}

	public void setCodPostal(String codPostal) {
		this.codPostal = codPostal;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	@Override
	public String toString() {
		return "Proveedor [id=" + id + ", nombre=" + nombre + ", codPostal=" + codPostal + ", descripcion="
				+ descripcion + "]";
	}

}
