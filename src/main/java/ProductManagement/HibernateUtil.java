package ProductManagement;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	private static SessionFactory factory;

	static {
		factory = new Configuration().configure("hibernate.product.cfg.xml").addAnnotatedClass(Product.class).buildSessionFactory();
	}

	public static SessionFactory getSessionFactory() {
		return factory;
	}
}
