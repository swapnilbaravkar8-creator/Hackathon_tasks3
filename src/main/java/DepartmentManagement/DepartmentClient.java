package DepartmentManagement;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class DepartmentClient {

	public static void main(String[] args) {

		Session session = HibernateUtil.getSessionFactory().openSession();

		Transaction tx = null;

		try {

			Employee e1 = new Employee("Rahul", 30000);
			Employee e2 = new Employee("Amit", 35000);
			Employee e3 = new Employee("suyash", 40000);

			List<Employee> list = new ArrayList<>();

			list.add(e1);
			list.add(e2);
			list.add(e3);

			Department d = new Department("IT", list);

			e1.setDepartment(d);
			e2.setDepartment(d);
			e3.setDepartment(d);

			tx = session.beginTransaction();

			session.persist(d);

			tx.commit();

			System.out.println("Department Saved Successfully");

			System.out.println("\n===== DEPARTMENT DETAILS =====");

			Department dept = session.get(Department.class, 1);

			System.out.println("Department ID: " + dept.getDepartmentId());

			System.out.println("Department Name: " + dept.getDepartmentName());

			System.out.println("\n===== EMPLOYEE DETAILS =====");

			for (Employee e : dept.getEmployees()) {

				System.out.println("Employee ID: " + e.getEmployeeId());

				System.out.println("Employee Name: " + e.getEmployeeName());

				System.out.println("Salary: " + e.getSalary());

				System.out.println("----------------------");
			}

		} catch (Exception e) {

			if (tx != null && tx.isActive()) {
				tx.rollback();
			}

			e.printStackTrace();

		} finally {

			session.close();

			HibernateUtil.getSessionFactory().close();
		}
	}
}
