package DAO;

import modelo.Categoria;
import modelo.Producto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class CategoriaDAO {
    private final SessionFactory sessionFactory;

    public CategoriaDAO(SessionFactory sessionFactory) {this.sessionFactory = sessionFactory;}

    public List<Categoria> listarTodos() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT DISTINCT c FROM Categoria c ",
                    Categoria.class
            ).getResultList();
        }
    }
}
