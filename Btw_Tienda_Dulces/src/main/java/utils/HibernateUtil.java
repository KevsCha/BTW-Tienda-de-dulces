package utils;

import modelo.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private HibernateUtil() {
    }

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Producto.class)
                    .addAnnotatedClass(Usuario.class)
                    .addAnnotatedClass(Pais.class)
                    .addAnnotatedClass(Categoria.class)
                    .addAnnotatedClass(Proveedor.class)
                    .addAnnotatedClass(Etiqueta.class)
                    .addAnnotatedClass(DetallePedidoProveedor.class)
                    .addAnnotatedClass(DetallePedidoTienda.class)
                    .addAnnotatedClass(Pedido.class)
                    .addAnnotatedClass(DatosBancarios.class)
                    .addAnnotatedClass(Direccion.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError("Error inicializando SessionFactory: " + ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null && !SESSION_FACTORY.isClosed()) {
            SESSION_FACTORY.close();
        }
    }
}
