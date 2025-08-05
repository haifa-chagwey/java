package com.haifachagwey.hibernatejpademo;

import com.haifachagwey.hibernatejpademo.dao.StudentDAO;
import com.haifachagwey.hibernatejpademo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HibernateJpaDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateJpaDemoApplication.class, args);
	}

//	From the spring boot framework
//	Executed after the spring beans have been loaded
	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
//		return runner -> {
//			System.out.println("Hello World");
//		};
		return runner -> {
//			createStudent(studentDAO);
//			createMultipleStudents(studentDAO);
//			readStudent(studentDAO);
//			queryForStudents(studentDAO);
//			queryForStudentsByFirstName(studentDAO);
//			updateStudent(studentDAO);
//			deleteStudent(studentDAO);
//			deleteAllStudents(studentDAO);
		};
	}

	private void createStudent(StudentDAO studentDAO) {
		Student tempStudent = new Student("Haifa", "Chagwey", "haifachagwey@gmail.com");
		studentDAO.save(tempStudent);
		System.out.println("Generated id for the new student: " + tempStudent.getId());
	}

	private void createMultipleStudents(StudentDAO studentDAO) {
		Student tempStudent = new Student("Haifa", "Chagwey", "haifachagwey@gmail.com");
		studentDAO.save(tempStudent);
		System.out.println("Generated id for the new student: " + tempStudent.getId());
		Student tempStudent2 = new Student("Haithem", "Chagwey", "haithemchagwey@gmail.com");
		studentDAO.save(tempStudent2);
		System.out.println("Generated id for the new student: " + tempStudent2.getId());

	}

	private void readStudent(StudentDAO studentDAO) {
		Student tempStudent = new Student("Haithem", "Chagwey", "haithemchagwey@gmail.com");
		studentDAO.save(tempStudent);
		int studentId = tempStudent.getId();
		System.out.println("Generated id for the new student: " + studentId);
		Student myStudent = studentDAO.findById(studentId);
		System.out.println("New student: " + myStudent);
	}

	private void queryForStudents(StudentDAO studentDAO) {
		List<Student> students = studentDAO.findAll();
		for (Student tempStudent : students) {
			System.out.println(tempStudent);
		}
	}

	private void queryForStudentsByFirstName(StudentDAO studentDAO) {
		List<Student> students = studentDAO.findByFirstName("Haithem");
		for (Student tempStudent : students) {
			System.out.println(tempStudent);
		}
	}

	private void updateStudent(StudentDAO studentDAO) {
		int studentId = 3;
		Student student = studentDAO.findById(studentId);
		student.setFirstName("ali");
		student.setLastName("chagwey");
		student.setEmail("alichagwey@gmail.com");
		studentDAO.update(student);
		System.out.println("Updated student" + student);

	}

	private void deleteStudent(StudentDAO studentDAO) {
		Integer studentId = 4;
		studentDAO.delete(studentId);
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		int numRowsDeleted = studentDAO.deleteAll();
		System.out.println("NumRowsDeleted" + numRowsDeleted);
	}

}
