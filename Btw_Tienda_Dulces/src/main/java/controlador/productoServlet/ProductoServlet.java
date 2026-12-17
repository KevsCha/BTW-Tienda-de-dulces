package controlador.productoServlet;

import DAO.CategoriaDAO;
import DAO.PaisDAO;
import DAO.ProductoDAO;
import DAO.ProvedorDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Categoria;
import modelo.Pais;
import modelo.Producto;
import modelo.Provedor;
import utils.HibernateUtil;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "productoServlet", urlPatterns = {"/productoServlet"})
public class ProductoServlet extends HttpServlet {

    private ProductoDAO productoDAO;
    private CategoriaDAO categoriaDAO;
    private PaisDAO paisDAO;
    private ProvedorDAO provedorDAO;

    @Override
    public void init() throws ServletException{
        this.productoDAO = new ProductoDAO(HibernateUtil.getSessionFactory());
        this.categoriaDAO = new CategoriaDAO(HibernateUtil.getSessionFactory());
        this.paisDAO = new PaisDAO(HibernateUtil.getSessionFactory());
        this.provedorDAO = new ProvedorDAO(HibernateUtil.getSessionFactory());
    }

    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        Integer id = 0;
        String action = request.getParameter("action");
        System.out.println("Entrada desde una peticion: " + action);
        switch (action.toLowerCase()){
            case "mostrar":{
                List<Producto> productos = productoDAO.listarTodos();
                request.setAttribute("listaProductos", productos);
                System.out.println(productos);
                request.getRequestDispatcher("/vista/mostraProductos.jsp").forward(request, response);
                break;
            }
            case "alta":{
                //cargar todos los parametros que llegan de la pagina y pasarle al DAO
                Producto producto = null; // Cambiar y procesar
                productoDAO.setProducto(producto);
                break;
            }
            case "update":{
                //Recibir un id para buscarlo
                System.out.println("entre para actualizar");
                String idParam = request.getParameter("id");

                //Aqui obtengo el id y puedo traer los dato s para mostrar en la vista de editar
                id = Integer.parseInt(idParam);
                System.out.println("El id de usuario es: " + id);
                //Armar el producto
                Producto productoUpdate = productoDAO.getProductoById(id); //Procesar con los nuevos datos
                //productoDAO.updateProducto(id, productoUpdate);
                break;
            }
            case  "delete":{
                //Eliminar por Id del producto
                id = 0;
                productoDAO.deleteProducto(id);
                break;
            }
            case "prepare_data":{
                ///vista/editarProducto.jsp
                System.out.println("Entro a preparar los datos");
                Integer idProd = Integer.parseInt(request.getParameter("id"));
                Producto productoAntiguo = productoDAO.getProductoById(idProd);
                List<Categoria> listaCategoria = categoriaDAO.listarTodos();
                List<Provedor> listProvedor = provedorDAO.listaTodos();
                List<Pais> listPais = paisDAO.listarPais();

                request.setAttribute("productoAntiguo", productoAntiguo);
                request.setAttribute("listaPaises", listPais);
                request.setAttribute("listaCategoria", listaCategoria);
                request.setAttribute("listaProvedores", listProvedor);
                request.getRequestDispatcher("/vista/editarProducto.jsp").forward(request, response);
                break;
            }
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
