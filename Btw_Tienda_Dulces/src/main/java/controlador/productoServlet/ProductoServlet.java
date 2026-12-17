package controlador.productoServlet;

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

@WebServlet(name = "productoServlet", urlPatterns = {"/productoServlet"})
public class ProductoServlet extends HttpServlet {

    private ProductoDAO productoDAO;

    @Override
    public void init() throws ServletException{
        this.productoDAO = new ProductoDAO(HibernateUtil.getSessionFactory());
    }

    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        Integer id = 0;
        String action = request.getParameter("action");
        System.out.println("Entrada desde una peticion: " + action);
        switch (action.toLowerCase()){
            case "mostrar":
                List<Producto> productos = productoDAO.listarTodos();
                request.setAttribute("listaProductos", productos);
                System.out.println(productos);
                System.out.println("mandando datos");
                request.getRequestDispatcher("/vista/mostraProductos.jsp").forward(request, response);
                break;
            case "alta":
                //cargar todos los parametros que llegan de la pagina y pasarle al DAO
                Producto producto = null; // Cambiar y procesar
                productoDAO.setProducto(producto);
                break;
            case "update":
                //Recibir un id para buscarlo
                System.out.println("entre para actualizar");

                String idParam = request.getParameter("id");
                id = Integer.parseInt(idParam);
                //Armar el producto
                Producto producto1 = null; //Procesar con los nuevos datos


                productoDAO.updateProducto(id, producto1);
                break;
            case  "delete":
                //Eliminar por Id del producto
                id = 0;
                productoDAO.deleteProducto(id);
                break;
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
