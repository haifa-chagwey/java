package com.haifachagwey.test;

import com.haifachagwey.component.MvcTestingExampleApplication;
import com.haifachagwey.component.dao.ApplicationDao;
import com.haifachagwey.component.models.CollegeStudent;
import com.haifachagwey.component.models.StudentGrades;
import com.haifachagwey.component.service.ApplicationService;
import org.junit.jupiter.api.*;
import org.mockito.internal.util.MockUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.ApplicationContext;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@SpringBootTest(classes = MvcTestingExampleApplication.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MockBeanAnnotationTest {

    @Autowired
    ApplicationContext context;

    @Autowired
    CollegeStudent collegeStudent;

    @Autowired
    StudentGrades studentGrades;

    // Instead of using Mockito: @Mock and @InjectMocks, we use Spring Boot support: @MockBean and @Autowired
    // @MockBean: includes Mockito @Mock functionality
    // Also adds mock bean to Spring ApplicationContext, if existing bean is there, the mock bean will replace it,
    // thus making the mock bean available for injection with @Autowired
    // Use Spring Boot @MockBean when you need to inject mocks
    // AND
    // inject regular beans from application context

    @MockBean
    private ApplicationDao applicationDao;

    @Autowired
    // Telling Spring to create an ApplicationService instance by injecting all dependencies (annotated with @Mock or @Spy and non-mock dependencies)
    private ApplicationService applicationService;

    @BeforeEach
    public void beforeEach() {
        collegeStudent.setFirstname("Eric");
        collegeStudent.setLastname("Roby");
        collegeStudent.setEmailAddress("eric.roby@luv2code.com");
        collegeStudent.setStudentGrades(studentGrades);
    }

    @Test
    @DisplayName("When and verify")
    @Order(0)
    public void assertEqualsTestAddGrades() {
        System.out.println("applicationService = " + applicationService + ", is it a bean = " + (context.getBean("applicationDao") == this.applicationService.getApplicationDao()) );
        System.out.println("applicationService.getApplicationDao() = " + applicationService.getApplicationDao() + ", is it a bean = " + (context.getBean("applicationService") == this.applicationService) );
        System.out.println("applicationService.getMyDao() = " + applicationService.getMyDao() + ", is it a bean = " + ( context.getBean("myDao") == this.applicationService.getMyDao()));
        System.out.println("isMock(applicationService.getApplicationDao() = " + MockUtil.isMock(applicationService.getApplicationDao()));
//        Output:
//        applicationService = com.luv2code.component.service.ApplicationService@326d27ac, is it a bean = true
//        applicationService.getApplicationDao() = applicationDao bean, is it a bean = true
//        applicationService.getMyDao() = com.luv2code.component.dao.MyDao@5fbe155, is it a bean = true
//        isMock(applicationService.getApplicationDao() = true

        // When I call addGradeResultsForSingleClass of applicationDao class return 100.00
        // When() requires an argument which has to be 'a method call on a mock'
        when(applicationDao.addGradeResultsForSingleClass(
                studentGrades.getMathGradeResults())).thenReturn(100.00);
        // We have a normal JUnit testing
        // The service uses the DAO that has been set up to return 100.0
        assertEquals(100, applicationService.addGradeResultsForSingleClass(
                collegeStudent.getStudentGrades().getMathGradeResults()));
        // Verify the DAO method was called
        verify(applicationDao).addGradeResultsForSingleClass(studentGrades.getMathGradeResults());
        // How many times was called
        verify(applicationDao, times(1)).addGradeResultsForSingleClass(
                studentGrades.getMathGradeResults());
    }

    @Test
    @DisplayName("Find Gpa")
    @Order(1)
    public void assertEqualsTestFindGpa() {
        when(applicationDao.findGradePointAverage(studentGrades.getMathGradeResults())).thenReturn(88.31);
        assertEquals(88.31, applicationService.findGradePointAverage(collegeStudent.getStudentGrades().getMathGradeResults()));
    }

    @Test
    @DisplayName("Not Null")
    @Order(2)
    public void testAssertNotNull() {
        when(applicationDao.checkNull(studentGrades.getMathGradeResults()))
                .thenReturn(true);
        assertNotNull(applicationService.checkNull(collegeStudent.getStudentGrades().getMathGradeResults()), "Object should not be null");
    }

    @Test
    @DisplayName("Throw runtime exception")
    @Order(3)
    public void throwRuntimeError() {
        CollegeStudent nullStudent = (CollegeStudent) context.getBean("collegeStudent");
        doThrow(new RuntimeException()).when(applicationDao).checkNull(nullStudent);
        assertThrows(RuntimeException.class, () -> applicationService.checkNull(nullStudent));
        verify(applicationDao, times(1)).checkNull(nullStudent);
    }

    @Test
    @DisplayName("Multiple Stubbing")
    @Order(4)
    public void stubbingConsecutiveCalls() {
        CollegeStudent nullStudent = (CollegeStudent) context.getBean("collegeStudent");
        when(applicationDao.checkNull(nullStudent))
                .thenThrow(new RuntimeException())
                .thenReturn("Do not throw exception second time");
        assertThrows(RuntimeException.class, () -> applicationService.checkNull(nullStudent));
        assertEquals("Do not throw exception second time", applicationService.checkNull(nullStudent));
        verify(applicationDao, times(2)).checkNull(nullStudent);
    }
}
