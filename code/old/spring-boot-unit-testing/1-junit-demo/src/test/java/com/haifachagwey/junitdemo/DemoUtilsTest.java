package com.haifachagwey.junitdemo;

import org.junit.jupiter.api.*;
import java.time.Duration;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


// Code coverage:

// Code coverage measures how many methods/lines are called by your tests.
// Coverage is represented as a percentage: 50% coverage etc ...
// In general, the higher the coverage the better.
// However, 100% is not always attainable.
// On most teams, 70%-80% is acceptable.
// Code Coverage is only a metric and can be easily tricked with bad tests.

// Intellij has built-in support for code coverage.
// We can generate code coverage and unit test reports in the IDE.
// Also, we can generate HTML output for viewing the web browser.

// Showing code coverage reports =button=> Run 'TestFile' with coverage
// Generate code coverage reports html file =button=> Generate Code Report
// Generate unit test reports html file =button=> Export test results

// If we are not using Intellij, we can do the same thing using Maven.

// We need Maven Surefire plugin so that Maven can find the unit tests
// We need Maven Surefire-report plugin so that Maven can generate HTML unit test report

// ----------------------------------------------------------------------------------

// Removes parentheses and replaces underscore with a space
//@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)

// Removes parentheses
//@DisplayNameGeneration(DisplayNameGenerator.Simple.class)

// Generates sentence based on test class name and test method name
//@DisplayNameGeneration(DisplayNameGenerator.IndicativeSentences.class)

//@TestMethodOrder(MethodOrderer.DisplayName.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DemoUtilsTest {

    DemoUtils demoUtils;

    @BeforeEach
    void setupBeforeEach() {
        // Create object before each test
        demoUtils = new DemoUtils();
        System.out.println("@BeforeEach executes before the execution of each test method");
    }

    @AfterEach
    void setupAfterEach() {
        System.out.println("@AfterEach executes after the execution of each test method");
        System.out.println();
    }

    @BeforeAll
    static void setupBeforeEachClass() {
        System.out.println("@BeforeAll executes only once before all test methods execution in the class");
    }

    @AfterAll
    static void setupAfterEachClass() {
        System.out.println("@AfterAll executes only once before all test methods execution in the class");
    }

    @Test
    @DisplayName("Equals and Not Equals")
    void testEqualsAndNotEquals() {
        System.out.println("Running test: testEqualsAndNotEquals");
        assertEquals(6, demoUtils.add(2, 4), "2+4 must be 6");
        assertNotEquals(6, demoUtils.add(1, 9), "1+9 must not be 6");
//        assertNotEquals("", demoUtils.add(1, 9), "1+9 must not be 6");
    }

    @Test
    @DisplayName("Multiply")
    void testMultiply() {
        assertEquals(12, demoUtils.multiply(3, 4), "3*4 must be 12");
    }

    @Test
    @DisplayName("Null And Not Null")
    void testNullAndNotNull() {
        System.out.println("Running test: testNullAndNotNull");
        String str1 = null;
        String str2 = "luv2code";
        assertNull(demoUtils.checkNull(str1), "Object should be null");
//        assertEquals(null, demoUtils.checkNull(str1));
        assertNotNull(demoUtils.checkNull(str2), "Object should not be null");
//        assertEquals(str2, demoUtils.checkNull(str2));
    }

    @Test
    @DisplayName("Same and Not Same")
    void testSameAndNotSame() {
        String str = "Academy";
        assertSame(demoUtils.getAcademy(), demoUtils.getAcademyDuplicate(), "Objects should refer to same object");
        assertNotSame(str, demoUtils.getAcademy(), "Objects should not refer to same object");
    }

    @Test
    @DisplayName("True and False")
    void testTrueAndFalse() {
        int gradeOne = 10;
        int gradeTwo = 5;
        assertTrue(demoUtils.isGreater(gradeOne, gradeTwo), "This should return true");
        assertFalse(demoUtils.isGreater(gradeTwo, gradeOne), "This should return false");
    }

    @Test
    @DisplayName("Arrays Equals")
    void testArraysEquals() {
        String[] stringArrays = {"A", "B", "C"};
        assertArrayEquals(stringArrays, demoUtils.getFirstThreeLettersOfAlphabet(),"Arrays should be the sane");
    }

    @Test
    @DisplayName("Iterable equals")
    @Order(-1)
    void testIterableEquals() {
        List<String> list = List.of("luv", "2", "code");
        assertIterableEquals(list, demoUtils.getAcademyInList(),"Expected list should be same as actual list");
    }


    @Test
    @DisplayName("Lines match")
    @Order(0)
    void testLinesMatch() {
        List<String> list = List.of("luv", "2", "code");
        assertLinesMatch(list, demoUtils.getAcademyInList(),"Lines should match");
    }

    @Test
    @DisplayName("Throws and does not throw")
    void testThrowsAndDoesNotThrow() {
        // We have to provide lambda expression
        assertThrows(Exception.class, () -> demoUtils.throwException(-1), "should throw exception");
        assertDoesNotThrow(() -> demoUtils.throwException(5), "should not throw exception");
    }

    @Test
    @DisplayName("Timeout")
    void testTimeout() {
        assertTimeoutPreemptively(Duration.ofSeconds(3), () -> demoUtils.checkTimeout(), "Method should execute in 3 seconds");
    }

}
