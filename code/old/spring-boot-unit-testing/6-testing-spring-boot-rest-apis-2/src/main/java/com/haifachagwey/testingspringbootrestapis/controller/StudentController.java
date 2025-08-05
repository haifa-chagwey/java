package com.haifachagwey.testingspringbootrestapis.controller;

import com.haifachagwey.testingspringbootrestapis.exception.StudentNotFoundException;
import com.haifachagwey.testingspringbootrestapis.models.CollegeStudent;
import com.haifachagwey.testingspringbootrestapis.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/{id}")
    public CollegeStudent getStudent(@PathVariable Integer id) throws StudentNotFoundException {
         return studentService.getStudent(id);
    }
}
