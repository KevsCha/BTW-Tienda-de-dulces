package modelo;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer id;
	
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "total", nullable = false, precision = 10, scale = 2)
    private Double total;

    @Column(name = "estado", nullable = false, length = 40)
    private String estado;

    @Column(name = "metodo_pago", length = 50)
    private String metodoPago;

    @Column(name = "estado_pago", nullable = false, length = 40)
    private String estadoPago;

    @Column(name = "fecha_pago")
    private LocalDateTime fechaPago;

    @Column(name = "descripcion", length = 500)
    private String observaciones;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePedidoTienda> detalles;

	public Pedido(Integer id, Usuario usuario, LocalDateTime fecha, Double total, String estado, String metodoPago,
			String estadoPago, LocalDateTime fechaPago, String observaciones, List<DetallePedidoTienda> detalles) {
		this.id = id;
		this.usuario = usuario;
		this.fecha = fecha;
		this.total = total;
		this.estado = estado;
		this.metodoPago = metodoPago;
		this.estadoPago = estadoPago;
		this.fechaPago = fechaPago;
		this.observaciones = observaciones;
		this.detalles = detalles;
	}

	public Pedido() {	}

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

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getMetodoPago() {
		return metodoPago;
	}

	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}

	public String getEstadoPago() {
		return estadoPago;
	}

	public void setEstadoPago(String estadoPago) {
		this.estadoPago = estadoPago;
	}

	public LocalDateTime getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDateTime fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public List<DetallePedidoTienda> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetallePedidoTienda> detalles) {
		this.detalles = detalles;
	}

	@Override
	public String toString() {
		return "Pedido [id=" + id + ", fecha=" + fecha + ", total=" + total + ", estado=" + estado
				+ ", metodoPago=" + metodoPago + ", estadoPago=" + estadoPago + ", fechaPago=" + fechaPago
				+ ", observaciones=" + observaciones + "]";
	}

}
