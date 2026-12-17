package DAO;

import modelo.Provedor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class ProvedorDAO {
    private final SessionFactory sessionFactory;

    public ProvedorDAO(SessionFactory sessionFactory){ this.sessionFactory = sessionFactory;}

    public List<Provedor> listaTodos(){
        try (Session session = sessionFactory.openSession()){
            return session.createQuery(
                    "SELECT DISTINCT p FROM Provedor p",
                    Provedor.class
            ).getResultList();

        }
    }
}
