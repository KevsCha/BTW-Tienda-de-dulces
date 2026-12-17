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
import java.math.BigDecimal;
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
                //Datos que llegan desde el JSP xd
                String idParam = request.getParameter("id");
                String nombre = request.getParameter("nombre");
                String precioUn = request.getParameter("precioUnitario");
                String categoriaId = request.getParameter("categoriaId");
                String paisId = request.getParameter("paisId");
                String provedorId = request.getParameter("provedorId");
                String stock = request.getParameter("stock");
                String alergenos = request.getParameter("alergenos");
                String imgURL = request.getParameter("imagenUrl");
                String activo = request.getParameter("activo");
                String descripcion = request.getParameter("descripcion");

                //Aqui obtengo el id y puedo traer los dato s para mostrar en la vista de editar
                //Manejar y convertir de String a sus respectivos datos
                id = Integer.parseInt(idParam);
                Integer stockInt = Integer.parseInt(stock);
                BigDecimal p_unitarioB_D = new BigDecimal(precioUn);
                boolean activo_bol = activo.equals("1");
                Integer categoriaInt = Integer.parseInt(categoriaId);
                Integer provedorInt = Integer.parseInt(provedorId);
                Integer paisInt = Integer.parseInt(paisId);
                Pais paisObj = new Pais();
                paisObj.setId(paisInt);

                Categoria categoriaObj = new Categoria();
                categoriaObj.setId(categoriaInt);

                Provedor provedorObj = new Provedor();
                provedorObj.setId(provedorInt);


                System.out.println("El id de usuario es: " + id);

                //Armar el producto
                Producto productoNuevo = new Producto(id,
                        nombre,
                        descripcion,
                        p_unitarioB_D,
                        stockInt,
                        alergenos,
                        activo_bol,
                        paisObj,
                        categoriaObj,
                        provedorObj
                );

                productoDAO.updateProducto(id, productoNuevo);
                response.sendRedirect(request.getContextPath() + "/productoServlet?action=mostrar");
                //request.getRequestDispatcher("/vista/mostraProductos.jsp").forward(request, response);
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
