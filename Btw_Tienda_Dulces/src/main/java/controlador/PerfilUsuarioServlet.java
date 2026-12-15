package controlador;

import java.io.IOException;
import java.time.LocalDateTime;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Usuario;

@WebServlet("/PerfilUsuarioServlet")
public class PerfilUsuarioServlet extends HttpServlet {
	private static final long serialVersionUID = -2449817333409762772L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Aquí se recuperará el usuario real de la sesión o de la BD (JPA)
		Usuario usuario = new Usuario();
		usuario.setNombre("Lucía");
		usuario.setApellidos("García");
		usuario.setEmail("lucia@example.com");
		usuario.setRol("CLIENTE");
		usuario.setFechaRegistro(LocalDateTime.now());
		request.setAttribute("usuario", usuario);

		request.getRequestDispatcher("/vista/PerfilUsuario.jsp").forward(request, response);
	}
}