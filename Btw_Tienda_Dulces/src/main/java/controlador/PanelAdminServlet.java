package controlador;

import DAO.ProductoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Producto;
import utils.HibernateUtil;

import java.io.IOException;
import java.util.List;

@WebServlet (name = "panelAdmin", urlPatterns = {"/panelAdmin"})
public class PanelAdminServlet extends HttpServlet {

    private ProductoDAO productoDAO;
    @Override
    public void init() throws ServletException{
        this.productoDAO = new ProductoDAO(HibernateUtil.getSessionFactory());
    }
    //Pes
    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String btnPeticion = request.getParameter("action");
        System.out.println(btnPeticion);
        //request.getRequestDispatcher("vista/panelAdmin.jsp").forward(request, response);
        if (btnPeticion.equals("mostrarTodosUsuarios")){
            System.out.println("deberia traer los datos");
            List<Producto> productos = productoDAO.listarTodos();
            request.setAttribute("listaUsuarios", productos);
            request.getRequestDispatcher("/vista/panelAdmin.jsp").forward(request, response);
        }


    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doGet (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
