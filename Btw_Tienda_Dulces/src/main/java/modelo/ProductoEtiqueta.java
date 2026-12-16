package modelo;

import jakarta.persistence.*;

//@Entity
//@Table(name = "producto_etiqueta")
public class ProductoEtiqueta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_producto_etiqueta")
	private Integer id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_producto")
	private Producto producto;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_etiqueta")
	private Etiqueta etiqueta;

	public ProductoEtiqueta(Integer id, Producto producto, Etiqueta etiqueta) {
		this.id = id;
		this.producto = producto;
		this.etiqueta = etiqueta;
	}

	public ProductoEtiqueta() {	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Etiqueta getEtiqueta() {
		return etiqueta;
	}

	public void setEtiqueta(Etiqueta etiqueta) {
		this.etiqueta = etiqueta;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	@Override
	public String toString() {
		return "ProductoEtiqueta [id=" + id + "]";
	}
	
}
