package StudentManagement;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	private static SessionFactory factory;

	static {
		factory = new Configuration().configure("hibernate.student.cfg.xml").addAnnotatedClass(Student.class).buildSessionFactory();
	}

	public static SessionFactory getSessionFactory() {
		return factory;
	}
}
