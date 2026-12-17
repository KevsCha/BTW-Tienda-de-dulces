package modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "detalle_pedido_provedor")
public class DetallePedidoProvedor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_detalle_provedor")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "id_producto")
	private Producto producto;

	@ManyToOne
	@JoinColumn(name = "id_provedor")
	private Provedor provedor;

	@Column(name = "cantidad", nullable = false)
	private Integer cantidad;

	@Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
	private BigDecimal precioUnitario;

	private LocalDateTime fecha;

	public DetallePedidoProvedor(Integer id, Producto producto, Provedor provedor, Integer cantidad,
								 BigDecimal precioUnitario, LocalDateTime fecha) {
		super();
		this.id = id;
		this.producto = producto;
		this.provedor = provedor;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.fecha = fecha;
	}

	public DetallePedidoProvedor() {
		super();

	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Provedor getProveedor() {
		return provedor;
	}

	public void setProveedor(Provedor provedor) {
		this.provedor = provedor;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public BigDecimal getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(BigDecimal precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	@Override
	public String toString() {
		return "DetallePedidoProveedor [id=" + id + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario
				+ ", fecha=" + fecha + "]";
	}

}
