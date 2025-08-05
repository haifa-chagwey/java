package com.haifachagwey.springrestdemo.rest;

import com.haifachagwey.springrestdemo.exception.StudentErrorResponse;
import com.haifachagwey.springrestdemo.entity.Student;
import com.haifachagwey.springrestdemo.exception.StudentNotFoundException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MyRestController {

    private List<Student> students;

    // Only load data once
    @PostConstruct
    public List<Student> loadData() {
        students = new ArrayList<>();
        students.add(new Student(1,"Haifa", "Chagwey"));
        students.add(new Student(2, "Haithem", "Chagwey"));
        return students;
    }

    // define endpoint for "/students"
    @GetMapping("/students")
    public List<Student> getStudents(){
//        Jackson will convert List<Student> to JSON array
        return this.students;
    }

    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId) {
        // Jackson will convert Student to JSON
        if((studentId >= students.size()) || (studentId < 0)) {
            throw new StudentNotFoundException("Student is not found " + studentId);
        }
        return this.students.get(studentId);
    }

//    It works, but ...
//    Exception handler code is only for the specific REST controller
//    Can't be reused by other controllers
//    Large projects has multiple controllers
//    => We need global exception handlers: Promotes reuse, centralizes exception handling

//    @ControllerAdvice is similar to an interceptor / filter
//    Preprocess requests to controllers
//    post-process responses to handle exceptions
//    Perfect for global exception handling
//    => Real time use of AOP (Aspect Oriented Programming)

//    Refactoring the code to use @ControllerAdvise for global exception handling

//    @ExceptionHandler
//    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){
//        StudentErrorResponse error = new StudentErrorResponse();
//        error.setStatus(HttpStatus.NOT_FOUND.value());
//        error.setMessage(exc.getMessage());
//        error.setTimeStamp(System.currentTimeMillis());
//        // return ResponseEntity
//        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
//    }
//
//    @ExceptionHandler
//    public ResponseEntity<StudentErrorResponse> handleException(Exception exc){
//        StudentErrorResponse error = new StudentErrorResponse();
//        error.setStatus(HttpStatus.BAD_REQUEST.value());
//        error.setMessage(exc.getMessage());
//        error.setTimeStamp(System.currentTimeMillis());
//        // return ResponseEntity
//        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
//    }


}
