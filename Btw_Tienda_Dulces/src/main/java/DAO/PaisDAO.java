package DAO;

import modelo.Pais;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class PaisDAO {
    private final SessionFactory sessionFactory;

    public PaisDAO(SessionFactory sessionFactory) {this.sessionFactory = sessionFactory;}

    public List<Pais> listarPais(){
        try (Session session = sessionFactory.openSession()){
            return session.createQuery(
              "SELECT DISTINCT p FROM Pais p",
              Pais.class
            ).getResultList();
        }
    }
}
