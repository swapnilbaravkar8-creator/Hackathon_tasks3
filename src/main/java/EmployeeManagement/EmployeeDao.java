
package EmployeeManagement;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmployeeDao {

	public void insertEmployee(Employee employee) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			session.persist(employee);

			tx.commit();

			System.out.println("Employee inserted successfully!");

		} catch (Exception e) {

			if (tx != null && tx.isActive()) {
				tx.rollback();
			}

			System.out.println("Insert failed!");
			e.printStackTrace();
		}
	}

	public void displayAllEmployees() {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			List<Employee> list = session.createQuery("FROM Employee", Employee.class).getResultList();

			if (list.isEmpty()) {

				System.out.println("No employees found!");

			} else {

				for (Employee e : list) {
					System.out.println(e);
				}
			}

		} catch (Exception e) {

			System.out.println("Display failed!");
			e.printStackTrace();
		}
	}

	public void searchEmployeeById(int id) {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			Employee employee = session.find(Employee.class, id);

			if (employee != null) {

				System.out.println(employee);

			} else {

				System.out.println("Employee not found!");
			}

		} catch (Exception e) {

			System.out.println("Search failed!");
			e.printStackTrace();
		}
	}

	public void updateSalary(int id, double salary) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			Employee employee = session.find(Employee.class, id);

			if (employee != null) {

				employee.setSalary(salary);

				tx.commit();

				System.out.println("Salary updated successfully!");

			} else {

				tx.rollback();

				System.out.println("Employee not found!");
			}

		} catch (Exception e) {

			if (tx != null && tx.isActive()) {
				tx.rollback();
			}

			System.out.println("Update failed!");
			e.printStackTrace();
		}
	}

	public void deleteEmployee(int id) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			Employee employee = session.find(Employee.class, id);

			if (employee != null) {

				session.remove(employee);

				tx.commit();

				System.out.println("Employee deleted successfully!");

			} else {

				tx.rollback();

				System.out.println("Employee not found!");
			}

		} catch (Exception e) {

			if (tx != null && tx.isActive()) {
				tx.rollback();
			}

			System.out.println("Delete failed!");
			e.printStackTrace();
		}
	}
}
