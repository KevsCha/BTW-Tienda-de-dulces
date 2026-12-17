package DAO;

import org.hibernate.Session;
import org.hibernate.Transaction;

import modelo.Pais;
import modelo.Usuario;
import utils.HibernateUtil;

public class UsuarioDAO {

	public Usuario buscarPorEmail(String email) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.createQuery("from Usuario u where u.email = :email", Usuario.class)
					.setParameter("email", email).uniqueResult();
		}
	}

	public void guardar(Usuario usuario, int idPais) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			// Referencia al país por su id, sin cargarlo entero
			Pais pais = session.getReference(Pais.class, idPais);
			usuario.setPais(pais);
			session.persist(usuario);
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw e;
		}
	}
}