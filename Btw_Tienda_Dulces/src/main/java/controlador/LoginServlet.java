package controlador;

import java.io.IOException;

import DAO.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Usuario;
import utils.HashUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("/vista/login.jsp").forward(req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String email = req.getParameter("email");
		String password = req.getParameter("password");

		if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
			req.setAttribute("error", "El email o la contraseña no son correctos.");
			req.getRequestDispatcher("/vista/login.jsp").forward(req, resp);
			return;
		}

		UsuarioDAO dao = new UsuarioDAO();
		Usuario usuario = dao.buscarPorEmail(email.trim());

		boolean correcto = false;
		if (usuario != null && usuario.getPassword() != null && usuario.getPassword().contains(":")) {
			String[] partes = usuario.getPassword().split(":", 2); // [salt, hash]
			correcto = HashUtil.verificarPassword(password, partes[0], partes[1]);
		}

		if (!correcto) {
			req.setAttribute("error", "El email o la contraseña no son correctos.");
			req.getRequestDispatcher("/vista/login.jsp").forward(req, resp);
			return;
		}

		HttpSession session = req.getSession();
		session.setAttribute("usuario", usuario);
		resp.sendRedirect(req.getContextPath() + "/index.jsp");
	}

}
