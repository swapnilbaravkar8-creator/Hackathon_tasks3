package ProductManagement;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class ProductClient {

	public static void main(String[] args) {

		Session session = HibernateUtil.getSessionFactory().openSession();

		Transaction tx = null;

		try {

			tx = session.beginTransaction();

			session.persist(new Product("Laptop", "Electronics", 55000, 10));
			session.persist(new Product("Mobile", "Electronics", 25000, 20));
			session.persist(new Product("Keyboard", "Electronics", 1500, 30));
			session.persist(new Product("Mouse", "Electronics", 800, 40));
			session.persist(new Product("Chair", "Furniture", 5000, 15));
			session.persist(new Product("Table", "Furniture", 8000, 10));
			session.persist(new Product("Shoes", "Fashion", 2000, 25));
			session.persist(new Product("Watch", "Fashion", 3500, 12));

			tx.commit();

			System.out.println("\n8 Products Inserted Successfully");

			System.out.println("\n===== ALL PRODUCTS =====");

			Query<Product> q1 = session.createQuery("from Product", Product.class);

			List<Product> list1 = q1.list();

			for (Product p : list1) {
				System.out.println(p);
			}

			System.out.println("\n===== ELECTRONICS PRODUCTS =====");

			Query<Product> q2 = session.createQuery("from Product where category = :cat", Product.class);

			q2.setParameter("cat", "Electronics");

			List<Product> list2 = q2.list();

			for (Product p : list2) {
				System.out.println(p);
			}

			System.out.println("\n===== PRICE GREATER THAN 5000 =====");

			Query<Product> q3 = session.createQuery("from Product where price > :price", Product.class);

			q3.setParameter("price", 5000.0);

			List<Product> list3 = q3.list();

			for (Product p : list3) {
				System.out.println(p);
			}


			System.out.println("\n===== PRODUCTS BETWEEN 1000 AND 10000 =====");

			Query<Product> q4 = session.createQuery("from Product where price between :min and :max", Product.class);

			q4.setParameter("min", 1000.0);
			q4.setParameter("max", 10000.0);

			List<Product> list4 = q4.list();

			for (Product p : list4) {
				System.out.println(p);
			}

			System.out.println("\n===== UPDATE QUANTITY =====");

			tx = session.beginTransaction();

			MutationQuery q5 = session.createMutationQuery("update Product set quantity = :qty where productId = :id");

			q5.setParameter("qty", 50);
			q5.setParameter("id", 1);

			int updated = q5.executeUpdate();

			tx.commit();

			System.out.println("Updated Products: " + updated);

			Product updatedProduct = session.get(Product.class, 1);

			System.out.println("Updated Product: " + updatedProduct);

			System.out.println("\n===== DELETE PRODUCT =====");

			tx = session.beginTransaction();

			MutationQuery q6 = session.createMutationQuery("delete from Product where productId = :id");

			q6.setParameter("id", 8);

			int deleted = q6.executeUpdate();

			tx.commit();

			System.out.println("Deleted Products: " + deleted);
			System.out.println("\n===== FINAL PRODUCT LIST =====");

			Query<Product> q7 = session.createQuery("from Product", Product.class);

			List<Product> finalList = q7.list();

			for (Product p : finalList) {
				System.out.println(p);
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
