package controlador;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Usuario;

@WebServlet("/PerfilUsuarioServlet")
public class PerfilUsuarioServlet extends HttpServlet {
	private static final long serialVersionUID = -2449817333409762772L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession sesion = request.getSession(false);
		Usuario usuario = null;
		// Si no hay sesión o usuario en la sesión, se redirige al usuario
		if (sesion != null) {
			usuario = (Usuario) sesion.getAttribute("usuarioLogeado");
		}
		if (usuario == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}

		// Si ha llegado hasta aquí es que el usuario ha iniciado sesión
			// Si más adelante hubiera que refrescarlo desde la BBDD con JPA, se consultaría aquí por usuario.getId()
		request.setAttribute("usuario", usuario);
		request.getRequestDispatcher("/vista/PerfilUsuario.jsp").forward(request, response);
	}
}