package com.haifachagwey.component;

import com.haifachagwey.component.models.CollegeStudent;
import com.haifachagwey.component.models.StudentGrades;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

// What do you need for Spring Boot unit testing:
// Support for Spring dependency injection
// Retrieve data from Spring application.properties
// Mock object support for web, data, REST APIs etc

// -----------------------------------------------------

// Loads the application context
// Support for Spring dependency injection
// You can access data from application.properties
@SpringBootTest
// In case when test package is different from src package
// @SpringBootTest(classes = MvcTestingExampleApplication.class)
public class ApplicationExampleTest {

    private static int count;

    @Value("${info.app.name}")
    private String appInfo;

    @Value("${info.app.description}")
    private String appDescription;

    @Value("${info.app.version}")
    private String appVersion;

    @Value("${info.school.name}")
    private String schoolName;

    @Autowired
    CollegeStudent student;

    @Autowired
    StudentGrades studentGrades;

    @Autowired
    ApplicationContext context;

    @BeforeEach
    public void beforeEach() {
        count = count + 1;
        System.out.println("Testing: " + appInfo + " which is " + appDescription + " Version: " + appVersion
         + ". Execution of test method " + count);
        student.setFirstname("Haifa");
        student.setLastname("Chagwey");
        student.setEmailAddress("haifachagwey@gmail.com");
        studentGrades.setMathGradeResults(new ArrayList<>(Arrays.asList(100.0, 85.00, 76.50, 91.75)));
        student.setStudentGrades(studentGrades);
    }

// We cannot use the @Autowired annotation in a class that is not a Spring-managed bean.
// The @Autowired annotation is used to inject dependencies into Spring beans,
// so the class must be part of the Spring application context for the dependency injection to work.

// In normal application code: @SpringBootTest does not make a class a bean.
// In test code: @SpringBootTest sets up a test-specific context,
// and the test class is treated like a Spring-managed bean for the purpose of injecting dependencies using @Autowired.

    @Test
    public void testFunction() {
        System.out.println("print the student here: " + this.student);
        // With @Autowired on top of Student attribute
        // print the student here: CollegeStudent{firstname='Haifa', lastname='Chagwey', emailAddress='haifachagwey@gmail.com', studentGrades=StudentGrades{mathGradeResults=[100.0, 85.0, 76.5, 91.75]}}
        // Without @Autowired on top of Student attribute
        // java.lang.NullPointerException: Cannot invoke "com.haifachagwey.component.models.CollegeStudent.setFirstname(String)" because "this.student" is null
    }

    @Test
    @DisplayName("Add grade results for student grades")
    public void addGradesResultsForStudentGrades() {
        assertEquals(353.25, studentGrades.addGradeResultsForSingleClass(student.getStudentGrades().getMathGradeResults()));
    }

    @Test
    @DisplayName("Add grade results for student grades not equal")
    public void addGradesResultsForStudentGradesAssertNotEquals() {
        assertNotEquals(0, studentGrades.addGradeResultsForSingleClass(student.getStudentGrades().getMathGradeResults()));
    }

    @Test
    @DisplayName("Is grade greater")
    public void isGradeGreaterStudentGrades() {
        assertTrue(studentGrades.isGradeGreater(90, 75), "failure, it should be true");
    }

    @Test
    @DisplayName("Is grade greater false")
    public void isGradeGreaterStudentGradesAssertFalse() {
        assertFalse(studentGrades.isGradeGreater(89, 92), "failure, it should be false");
    }

    @Test
    @DisplayName("Check null for student grades")
    public void checkNullForStudentGrades() {
        assertNotNull(studentGrades.checkNull(student.getStudentGrades().getMathGradeResults()), "object should be not null");
    }

    @Test
    @DisplayName("Create student without grade init")
    public void createStudentWithoutGradesInit() {
        CollegeStudent studentTwo = context.getBean("collegeStudent", CollegeStudent.class);
        studentTwo.setFirstname("Chad");
        studentTwo.setLastname("Darby");
        studentTwo.setEmailAddress("chad.darby@luv2code.com");
        assertNotNull(studentTwo.getFirstname());
        assertNotNull(studentTwo.getLastname());
        assertNotNull(studentTwo.getEmailAddress());
        assertNull(studentGrades.checkNull(studentTwo.getStudentGrades()));
    }

    @DisplayName("Verify students are prototypes")
    @Test
    public void verifyStudentsArePrototypes() {
        CollegeStudent studentTwo = context.getBean("collegeStudent", CollegeStudent.class);
        assertNotSame(student, studentTwo);
    }

    @DisplayName("Find Grade Point Average")
    @Test
    public void findGradePointAverage() {
        assertAll("Testing all assertEquals",
                () -> assertEquals(353.25, studentGrades.addGradeResultsForSingleClass(student.getStudentGrades().getMathGradeResults())),
                () -> assertEquals(88.31, studentGrades.findGradePointAverage(student.getStudentGrades().getMathGradeResults())));
    }
}
