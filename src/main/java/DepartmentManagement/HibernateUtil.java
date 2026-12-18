package DepartmentManagement;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	private static SessionFactory factory;

	static {
		factory = new Configuration().configure("hibernate.dept.cfg.xml").addAnnotatedClass(Department.class).addAnnotatedClass(Employee.class)
				.buildSessionFactory();
	}

	public static SessionFactory getSessionFactory() {
		return factory;
	}
}
