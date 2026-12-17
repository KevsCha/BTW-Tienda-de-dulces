package modelo;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Integer id;

	@Column(name = "nombre", nullable = false, length = 80)
	private String nombre;

	@Column(name = "apellido", nullable = false, length = 120)
	private String apellidos;

	@Column(name = "email", nullable = false, unique = true, length = 150)
	private String email;

	@Column(name = "pass", nullable = false, length = 255)
	private String password;

	@Column(name = "rol", nullable = false)
	private String rol;

	@Column(name = "fecha_registro", nullable = false)
	private LocalDateTime fechaRegistro;

	// Si direccion se mapea como objeto embebido/referencia
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_pais", nullable = false)
	private Pais pais;

	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private DatosBancarios datosBancarios;

	@OneToMany(mappedBy = "usuario")
	private List<Pedido> pedidos;

	public Usuario(Integer id, String nombre, String apellidos, String email, String password, String rol,
			LocalDateTime fechaRegistro, Pais pais, DatosBancarios datosBancarios, List<Pedido> pedidos) {
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.email = email;
		this.password = password;
		this.rol = rol;

		this.fechaRegistro = fechaRegistro;
		this.pais = pais;
		this.datosBancarios = datosBancarios;
		this.pedidos = pedidos;
	}

	public Usuario() {	}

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

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public DatosBancarios getDatosBancarios() {
		return datosBancarios;
	}

	public void setDatosBancarios(DatosBancarios datosBancarios) {
		this.datosBancarios = datosBancarios;
		}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

	public List<Pedido> getPedidos() {
		return pedidos;
	}

	public void setPedidos(List<Pedido> pedidos) {
		this.pedidos = pedidos;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", email=" + email
				+ ", rol=" + rol + ", fechaRegistro=" + fechaRegistro + "]";
	}

}
