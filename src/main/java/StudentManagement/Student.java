package StudentManagement;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int studentId;

	private String studentName;
	private String city;
	private String course;
	private double marks;

	public Student() {
	}

	public Student(String studentName, String city, String course, double marks) {

		this.studentName = studentName;
		this.city = city;
		this.course = course;
		this.marks = marks;
	}

	public int getStudentId() {
		return studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public String getCity() {
		return city;
	}

	public String getCourse() {
		return course;
	}

	public double getMarks() {
		return marks;
	}

	@Override
	public String toString() {
		return studentId + " | " + studentName + " | " + city + " | " + course + " | " + marks;
	}
}
