package com.haifachagwey.testingspringbootrestapis.service;

import com.haifachagwey.testingspringbootrestapis.exception.StudentNotFoundException;
import com.haifachagwey.testingspringbootrestapis.models.CollegeStudent;
import com.haifachagwey.testingspringbootrestapis.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@TestPropertySource("/application-test.properties")
@SpringBootTest
@AutoConfigureMockMvc
public class StudentServiceUnitTestTwo {

//    Mocking the repository
    @MockBean
    private StudentRepository studentRepository;

    @Autowired
    private StudentService studentService;

    @Test
    public void testGetStudent_whenStudentExists() throws StudentNotFoundException {
        CollegeStudent student = new CollegeStudent("Haifa", "Chagwey", "haifachagwey@gmail.com");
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
