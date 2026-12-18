package StudentManagement;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class StudentClient {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = null;

        try {


            tx = session.beginTransaction();

            session.persist(new Student("Rahul", "Pune", "Java", 85));
            session.persist(new Student("Amit", "Mumbai", "Python", 70));
            session.persist(new Student("Sneha", "Pune", "Java", 92));
            session.persist(new Student("Priya", "Nashik", "Python", 65));
            session.persist(new Student("Rohit", "Mumbai", "Java", 78));
            session.persist(new Student("Pooja", "Pune", "Python", 88));
            session.persist(new Student("Karan", "Nashik", "Java", 55));
            session.persist(new Student("Neha", "Pune", "Python", 95));

            tx.commit();

            System.out.println("8 Students Inserted Successfully");



            CriteriaBuilder cb =
                    session.getCriteriaBuilder();



            System.out.println("\n===== STUDENTS FROM PUNE =====");

            CriteriaQuery<Student> cq1 =
                    cb.createQuery(Student.class);

            Root<Student> root1 =
                    cq1.from(Student.class);

            cq1.select(root1);

            cq1.where(cb.equal(root1.get("city"), "Pune"));

            List<Student> list1 =
                    session.createQuery(cq1).getResultList();

            for (Student s : list1) {
                System.out.println(s);
            }



            System.out.println("\n===== MARKS GREATER THAN 75 =====");

            CriteriaQuery<Student> cq2 =
                    cb.createQuery(Student.class);

            Root<Student> root2 =
                    cq2.from(Student.class);

            cq2.select(root2);

            cq2.where(cb.gt(root2.get("marks"), 75.0));

            List<Student> list2 =
                    session.createQuery(cq2).getResultList();

            for (Student s : list2) {
                System.out.println(s);
            }


            // 4. STUDENTS BY COURSE

            System.out.println("\n===== JAVA STUDENTS =====");

            CriteriaQuery<Student> cq3 =
                    cb.createQuery(Student.class);

            Root<Student> root3 =
                    cq3.from(Student.class);

            cq3.select(root3);

            cq3.where(cb.equal(root3.get("course"), "Java"));

            List<Student> list3 =
                    session.createQuery(cq3).getResultList();

            for (Student s : list3) {
                System.out.println(s);
            }



            System.out.println("\n===== MARKS BETWEEN 60 AND 90 =====");

            CriteriaQuery<Student> cq4 =
                    cb.createQuery(Student.class);

            Root<Student> root4 =
                    cq4.from(Student.class);

            cq4.select(root4);

            cq4.where(
                    cb.between(root4.get("marks"), 60.0, 90.0)
            );

            List<Student> list4 =
                    session.createQuery(cq4).getResultList();

            for (Student s : list4) {
                System.out.println(s);
            }



            System.out.println("\n===== SORT BY MARKS =====");

            CriteriaQuery<Student> cq5 =
                    cb.createQuery(Student.class);

            Root<Student> root5 =
                    cq5.from(Student.class);

            cq5.select(root5);

            cq5.orderBy(cb.asc(root5.get("marks")));

            List<Student> list5 =
                    session.createQuery(cq5).getResultList();

            for (Student s : list5) {
                System.out.println(s);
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
