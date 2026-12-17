package controlador;

import java.io.IOException;
import java.time.LocalDateTime;

import DAO.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Usuario;
import utils.HashUtil;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

	private static final int PAIS_POR_DEFECTO = 3; // España en los datos de prueba

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("/vista/registro.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String nombre = req.getParameter("nombre");
		String apellido = req.getParameter("apellido");
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		if (nombre == null || nombre.isBlank() || apellido == null || apellido.isBlank() || email == null
				|| email.isBlank() || password == null || password.length() < 6) {
			req.setAttribute("error", "Rellena todos los campos (la contraseña debe ser de al menos 6 caracteres).");
			req.getRequestDispatcher("/vista/registro.jsp").forward(req, resp);
			return;
		}

		UsuarioDAO dao = new UsuarioDAO();
		if (dao.buscarPorEmail(email.trim()) != null) {
			req.setAttribute("error", "Ya existe una cuenta con ese email.");
			req.getRequestDispatcher("/vista/registro.jsp").forward(req, resp);
			return;
		}

		String salt = HashUtil.generarSalt();
		String hash = HashUtil.hashearPassword(password, salt);

		Usuario u = new Usuario();
		u.setNombre(nombre.trim());
		u.setApellidos(apellido.trim());
		u.setEmail(email.trim());
		u.setPassword(salt + ":" + hash);
		u.setRol("USUARIO");
		u.setFechaRegistro(LocalDateTime.now());

		dao.guardar(u, PAIS_POR_DEFECTO);
		resp.sendRedirect(req.getContextPath() + "/login");
	}
}