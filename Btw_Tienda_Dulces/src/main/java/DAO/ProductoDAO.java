package DAO;

import modelo.Categoria;
import modelo.Pais;
import modelo.Producto;
import modelo.Provedor;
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
    public boolean updateProducto(Integer id, Producto producto) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();

            Producto existe = session.find(Producto.class, id);
            if (existe == null) {
                tx.rollback();
                return false;
            }

            existe.setNombre(producto.getNombre());
            existe.setStock(producto.getStock());
            existe.setAlergenos(producto.getAlergenos());
            existe.setPrecioUnitario(producto.getPrecioUnitario());
            existe.setDescripcion(producto.getDescripcion());
            existe.setActivo(producto.getActivo());

            if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
                Categoria categoriaBD = session.find(Categoria.class, producto.getCategoria().getId());
                if (categoriaBD == null) {
                    tx.rollback();
                    return false;
                }
                existe.setCategoria(categoriaBD);
            } else {
                existe.setCategoria(null);
            }

            if (producto.getPais() != null && producto.getPais().getId() != null) {
                Pais paisBD = session.find(Pais.class, producto.getPais().getId());
                if (paisBD == null) {
                    tx.rollback();
                    return false;
                }
                existe.setPais(paisBD);
            } else {
                existe.setPais(null);
            }

            if (producto.getProvedor() != null && producto.getProvedor().getId() != null) {
                Provedor provedorBD = session.find(Provedor.class, producto.getProvedor().getId());
                if (provedorBD == null) {
                    tx.rollback();
                    return false;
                }
                existe.setProvedor(provedorBD);
            } else {
                existe.setProvedor(null);
            }

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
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
