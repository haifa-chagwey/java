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
import org.springframework.context.ApplicationContext;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;

@SpringBootTest(classes = MvcTestingExampleApplication.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MockAnnotationTest {

    @Autowired
    ApplicationContext context;

    @Autowired
    CollegeStudent collegeStudent;

    @Autowired
    StudentGrades studentGrades;

//    Creating an ApplicationDao mock
//    ApplicationDao applicationDao = new ApplicationDao(); (mock)
    @Mock
    private ApplicationDao applicationDao;

//    ---------------------------------------------------------------------------

//    We have to inject our applicationDao mock that we have created inside applicationService



//    System.out.println("applicationService = " + applicationService + ", is it a bean = " + (context.getBean("applicationDao") == this.applicationService.getApplicationDao()) );
//    System.out.println("applicationService.getApplicationDao() = " + applicationService.getApplicationDao() + ", is it a bean = " + (context.getBean("applicationService") == this.applicationService) );
//    System.out.println("applicationService.getMyDao() = " + applicationService.getMyDao() + ", is it a bean = " + ( context.getBean("myDao") == this.applicationService.getMyDao()));
//    System.out.println("isMock(applicationService.getApplicationDao() = " + MockUtil.isMock(applicationService.getApplicationDao()));
//    Output:
//    applicationService = com.luv2code.component.service.ApplicationService@370c1968, is it a bean = true
//    applicationService.getApplicationDao() = com.luv2code.component.dao.ApplicationDao@2f0bfe17, is it a bean = true
//    applicationService.getMyDao() = com.luv2code.component.dao.MyDao@3206174f, is it a bean = true
//    isMock(applicationService.getApplicationDao() = false

//    When setting @Autowired on top of applicationService field:

//    Creating an ApplicationService, ApplicationDao and MyDao beans
//    ApplicationService as = new ApplicationService();
//    Creating an ApplicationDao bean
//    ApplicationDao ad = new ApplicationDao();
//    Creating a MyDao bean
//    MyDao md = new MyDao();

//    Assign as to applicationService field
//    applicationService = as

//    Injecting applicationDao inside applicationService
//    applicationService.applicationDao = ad;

//    Injecting md inside applicationService
//    applicationService.myDao = md;

//    @Autowired

//    ------------------------------------------------------------

//    When setting @InjectMock on top of applicationService field:

//    Inject mock to the service
//    Inject mock dependencies
//    @InjectMocks: Telling spring boot to create ApplicationService instance by injecting ApplicationDAO mock dependency that we have created
//    Will only inject dependencies annotated with @Mock or @Spy, it won't handle any non-mock dependencies,
//    In our scenario, it will not create an instance of myDao class and inject it inside applicationService instance, the field will remain null
//    ApplicationService applicationService = new applicationService();
//    applicationService.applicationDao = applicationDao; (Assigning our mock that we have created to applicationService)

//    System.out.println("applicationService = " + applicationService + ", is it a bean = " + (context.getBean("applicationDao") == this.applicationService.getApplicationDao()) );
//    System.out.println("applicationService.getApplicationDao() = " + applicationService.getApplicationDao() + ", is it a bean = " + (context.getBean("applicationService") == this.applicationService) );
//    System.out.println("applicationService.getMyDao() = " + applicationService.getMyDao() + ", is it a bean = " + ( context.getBean("myDao") == this.applicationService.getMyDao()));
//    System.out.println("isMock(applicationService.getApplicationDao() = " + MockUtil.isMock(applicationService.getApplicationDao()));
//    Output:
//    applicationService = com.luv2code.component.service.ApplicationService@4317850d, is it a bean = false
//    applicationService.getApplicationDao() = applicationDao, is it a bean = false
//    applicationService.getMyDao() = null, is it a bean = false
//    isMock(applicationService.getApplicationDao() = true

//    Creating an instance of ApplicationService class
//    ApplicationService as = new ApplicationService();
//    Assign as to applicationService field
//    applicationService = as

//    Creating an instance ApplicationDao class
//    Injecting applicationDao inside applicationService
//    applicationService.applicationDao = applicationDao (Our mock that we have created);

//    It does not treat applicationDao field

    @InjectMocks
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
//        When I call addGradeResultsForSingleClass of applicationDao class return 100.00
//        When() requires an argument which has to be 'a method call on a mock'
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
        // Assert that the exception was thrown
        assertThrows(RuntimeException.class, () -> applicationService.checkNull(nullStudent));
        verify(applicationDao, times(1)).checkNull(nullStudent);
    }

    @Test
    @DisplayName("Multiple Stubbing")
    @Order(4)
    public void stubbingConsecutiveCalls() {
        CollegeStudent nullStudent = (CollegeStudent) context.getBean("collegeStudent");
        // First call ... throw exception
        // Consecutive calls ... do NOT throw exception. Just return a string
        when(applicationDao.checkNull(nullStudent))
                .thenThrow(new RuntimeException())
                .thenReturn("Do not throw exception second time");
        // First call
        assertThrows(RuntimeException.class, () -> applicationService.checkNull(nullStudent));
        // Second call
        assertEquals("Do not throw exception second time", applicationService.checkNull(nullStudent));
        verify(applicationDao, times(2)).checkNull(nullStudent);
    }

}
