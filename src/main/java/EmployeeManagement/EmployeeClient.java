package EmployeeManagement;

public class EmployeeClient {

	public static void main(String[] args) {

		EmployeeDao dao = new EmployeeDao();

		try {


			System.out.println("\n===== INSERT EMPLOYEE =====");

			Employee e1 = new Employee("Swapnil", "swapnil@gmail.com", "IT", 35000);

			Employee e2 = new Employee("Rahul", "rahul@gmail.com", "HR", 30000);

			Employee e3 = new Employee("Amit", "amit@gmail.com", "Finance", 40000);

			dao.insertEmployee(e1);
			dao.insertEmployee(e2);
			dao.insertEmployee(e3);


			System.out.println("\n===== DISPLAY ALL EMPLOYEES =====");

			dao.displayAllEmployees();


			System.out.println("\n===== SEARCH EMPLOYEE =====");

			dao.searchEmployeeById(e1.getEmployeeId());

			System.out.println("\n===== UPDATE SALARY =====");

			dao.updateSalary(e1.getEmployeeId(), 50000);

			System.out.println("\n===== UPDATED EMPLOYEE =====");

			dao.searchEmployeeById(e1.getEmployeeId());

			System.out.println("\n===== DELETE EMPLOYEE =====");

			dao.deleteEmployee(e2.getEmployeeId());

			System.out.println("\n===== FINAL EMPLOYEE LIST =====");

			dao.displayAllEmployees();

		} finally {

			HibernateUtil.shutdown();
		}
	}
}
