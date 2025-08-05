package com.haifachagwey.myapp.controller;

import com.haifachagwey.myapp.exceptionhandling.StudentOrGradeErrorResponse;
import com.haifachagwey.myapp.exceptionhandling.StudentOrGradeNotFoundException;
import com.haifachagwey.myapp.models.CollegeStudent;
import com.haifachagwey.myapp.models.Gradebook;
import com.haifachagwey.myapp.models.GradebookCollegeStudent;
import com.haifachagwey.myapp.service.StudentAndGradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class GradebookController {

//    @Autowired
//    private Environment env;


    @Value("${spring.profiles.active:}")
    private String activeProfiles;

    @Autowired
    private StudentAndGradeService studentAndGradeService;

    @Autowired
    private Gradebook gradebook;


    @RequestMapping(value = "/", method = RequestMethod.GET)
    public List<GradebookCollegeStudent> getGradebook() {
//        for (String profile : env.getActiveProfiles()) {
//            System.out.println("Current active profile: " + profile);
//        }

//        for (String profile : activeProfiles.split(",")) {
//            System.out.println("Current active profile = " + profile);
//        }
        gradebook = studentAndGradeService.getGradebook();
        return gradebook.getStudents();
    }

    @GetMapping("/studentInformation/{id}")
    public GradebookCollegeStudent getStudent(@PathVariable int id) {
        if (!studentAndGradeService.checkIfStudentExists(id)) {
            throw new StudentOrGradeNotFoundException("Student or Grade was not found");
        }
        GradebookCollegeStudent studentEntity = studentAndGradeService.getStudent(id);
        return studentEntity;
    }

    @PostMapping(value = "/")
    public List<GradebookCollegeStudent> createStudent(@RequestBody CollegeStudent student) {
        studentAndGradeService.createStudent(student.getFirstname(), student.getLastname(), student.getEmailAddress());
        gradebook = studentAndGradeService.getGradebook();
        return gradebook.getStudents();
    }

    @DeleteMapping("/student/{id}")
    public List<GradebookCollegeStudent> deleteStudent(@PathVariable int id) {
        if (!studentAndGradeService.checkIfStudentExists(id)) {
            throw new StudentOrGradeNotFoundException("Student or Grade was not found");
        }
        studentAndGradeService.deleteStudent(id);
        gradebook = studentAndGradeService.getGradebook();
        return gradebook.getStudents();
    }

    @PostMapping(value = "/grades")
    public GradebookCollegeStudent createGrade(@RequestParam("grade") double grade,
                                               @RequestParam("gradeType") String gradeType,
                                               @RequestParam("studentId") int studentId) {
        if (!studentAndGradeService.checkIfStudentExists(studentId)) {
            throw new StudentOrGradeNotFoundException("Student or Grade was not found");
        }
        boolean success = studentAndGradeService.createGrade(grade, studentId, gradeType);
        if (!success) {
            throw new StudentOrGradeNotFoundException("Student or Grade was not found");
        }
        GradebookCollegeStudent studentEntity = studentAndGradeService.getStudent(studentId);
        if (studentEntity == null) {
            throw new StudentOrGradeNotFoundException("Student or Grade was not found");
        }
        return studentEntity;
    }

    @DeleteMapping("/grades/{id}/{gradeType}")
    public GradebookCollegeStudent deleteGrade(@PathVariable int id, @PathVariable String gradeType) {
        int studentId = studentAndGradeService.deleteGrade(id, gradeType);
        if (studentId == 0) {
            throw new StudentOrGradeNotFoundException("Student or Grade was not found");
        }
        GradebookCollegeStudent studentEntity = studentAndGradeService.getStudent(studentId);
        return studentEntity;
    }

    @ExceptionHandler
    public ResponseEntity<StudentOrGradeErrorResponse> handleException(StudentOrGradeNotFoundException exc) {
        StudentOrGradeErrorResponse error = new StudentOrGradeErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<StudentOrGradeErrorResponse> handleException(Exception exc) {
        StudentOrGradeErrorResponse error = new StudentOrGradeErrorResponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
