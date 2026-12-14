package modelo;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {
	 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "precio_unitario")
    private Double precioUnitario;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "alergenos")
    private String alergenos;

    @Column(name = "activo")
    private Boolean activo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pais")
    private Pais pais;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proveedor")
    private Proveedor proveedor;

    @ManyToMany
    @JoinTable(
        name = "producto_etiqueta",
        joinColumns = @JoinColumn(name = "id_producto"),
        inverseJoinColumns = @JoinColumn(name = "id_etiqueta")
    )
    private List<Etiqueta> etiquetas;

    @OneToMany(mappedBy = "producto")
    private List<DetallePedidoTienda> detallesTienda;

    @OneToMany(mappedBy = "producto")
    private List<DetallePedidoProveedor> detallesProveedor;

	public Producto(Integer id, String nombre, String descripcion, Double precioUnitario, Integer stock,
			String alergenos, Boolean activo, Pais pais, Categoria categoria, Proveedor proveedor,
			List<Etiqueta> etiquetas, List<DetallePedidoTienda> detallesTienda,
			List<DetallePedidoProveedor> detallesProveedor) {
		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precioUnitario = precioUnitario;
		this.stock = stock;
		this.alergenos = alergenos;
		this.activo = activo;
		this.pais = pais;
		this.categoria = categoria;
		this.proveedor = proveedor;
		this.etiquetas = etiquetas;
		this.detallesTienda = detallesTienda;
		this.detallesProveedor = detallesProveedor;
	}

	public Producto() {	}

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

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(Double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public String getAlergenos() {
		return alergenos;
	}

	public void setAlergenos(String alergenos) {
		this.alergenos = alergenos;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Proveedor getProveedor() {
		return proveedor;
	}

	public void setProveedor(Proveedor proveedor) {
		this.proveedor = proveedor;
	}

	public List<Etiqueta> getEtiquetas() {
		return etiquetas;
	}

	public void setEtiquetas(List<Etiqueta> etiquetas) {
		this.etiquetas = etiquetas;
	}

	public List<DetallePedidoTienda> getDetallesTienda() {
		return detallesTienda;
	}

	public void setDetallesTienda(List<DetallePedidoTienda> detallesTienda) {
		this.detallesTienda = detallesTienda;
	}

	public List<DetallePedidoProveedor> getDetallesProveedor() {
		return detallesProveedor;
	}

	public void setDetallesProveedor(List<DetallePedidoProveedor> detallesProveedor) {
		this.detallesProveedor = detallesProveedor;
	}

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", precioUnitario="
				+ precioUnitario + ", stock=" + stock + ", alergenos=" + alergenos + ", activo=" + activo + "]";
	}

}
