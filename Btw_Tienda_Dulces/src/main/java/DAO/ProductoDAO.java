package DAO;

import modelo.Producto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class ProductoDAO {
    private final SessionFactory sessionFactory;

    public ProductoDAO(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }
    //Listar todos los productos
    public List<Producto> listarTodos() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT DISTINCT p FROM Producto p " +
                            "LEFT JOIN FETCH p.pais " +
                            "LEFT JOIN FETCH p.categoria " +
                            "LEFT JOIN FETCH p.provedor",
                    Producto.class
            ).getResultList();
        }
    }
    //modificar, se abre una transaccion
    public boolean updateProducto(Integer id, Producto producto){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();

            Producto existe = session.find(Producto.class, id);
            if(existe == null){
                tx.rollback();
                return false;
            }
            existe.setNombre(producto.getNombre());
            existe.setStock(producto.getStock());
            existe.setAlergenos(producto.getAlergenos());
            existe.setPrecioUnitario(producto.getPrecioUnitario());
            existe.setDescripcion(producto.getDescripcion());
            existe.setActivo(producto.getActivo());
            existe.setCategoria(producto.getCategoria());
            existe.setPais(producto.getPais());
            existe.setProveedor(producto.getProveedor());

            tx.commit();
            return true;
        }catch (Exception e){
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }
    //Dar Alta, Se abre una transaccion
    public void setProducto(Producto producto){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            session.persist(producto);
            tx.commit();
        }catch (Exception e){
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }
    //Eliminar,  se abre una transaccion
    public boolean deleteProducto(Integer id){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            Producto existente = session.find(Producto.class, id);
            if (existente == null){
                tx.rollback();
                return false;
            }
            session.remove(existente);
            tx.commit();
            return true;
        } catch (Exception e){
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }
    //Conseguir un solo Producto buscandolo por su ID
    public Producto getProductoById(Integer idProducto){
        try (Session session = sessionFactory.openSession()){
            return session.createQuery(
                            "SELECT p FROM Producto p " +
                                    "LEFT JOIN FETCH p.categoria " +
                                    "LEFT JOIN FETCH p.pais " +
                                    "LEFT JOIN FETCH p.provedor " +
                                    "WHERE p.id = :id",
                            Producto.class
                    )
                    .setParameter("id", idProducto)
                    .uniqueResult();
        }
    }
}
