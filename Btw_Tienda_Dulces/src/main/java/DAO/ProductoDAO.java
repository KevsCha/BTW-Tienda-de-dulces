package DAO;

import modelo.Producto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class ProductoDAO {
    private final SessionFactory sessionFactory;

    public ProductoDAO(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }
    //Listar
    public List<Producto> listarTodos() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Producto", Producto.class).getResultList();
        }

    }
    //Subir
    //Dar Alta
}
