package com.haifachagwey.testingspringbootrestapis.service;

import com.haifachagwey.testingspringbootrestapis.exception.StudentNotFoundException;
import com.haifachagwey.testingspringbootrestapis.models.CollegeStudent;
import com.haifachagwey.testingspringbootrestapis.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

// Unit Tests: Use @Mock and @InjectMocks, focus on the logic of the service in isolation.

@TestPropertySource("/application-test.properties")
@SpringBootTest
//@ExtendWith(MockitoExtension.class)
public class StudentServiceUnitTest {

    //    Mocking the repository
    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    public void testGetStudent_whenStudentExists() throws StudentNotFoundException {
        CollegeStudent student = new CollegeStudent(1,"Haifa", "Chagwey", "haifachagwey@gmail.com");
        when(studentRepository.findById(1)).thenReturn(Optional.of(student));
        CollegeStudent result = studentService.getStudent(1);
        assertNotNull(result);
        assertEquals("Haifa", result.getFirstname());
    }

    @Test
    public void testGetStudent_whenStudentDoesNotExist() {
        when(studentRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudent(1);
        });
    }
}
