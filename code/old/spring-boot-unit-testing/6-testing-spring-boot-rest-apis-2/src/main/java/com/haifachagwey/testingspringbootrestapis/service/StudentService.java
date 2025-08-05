package com.haifachagwey.testingspringbootrestapis.service;

import com.haifachagwey.testingspringbootrestapis.exception.StudentNotFoundException;
import com.haifachagwey.testingspringbootrestapis.models.CollegeStudent;
import com.haifachagwey.testingspringbootrestapis.models.Gradebook;
import com.haifachagwey.testingspringbootrestapis.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public CollegeStudent getStudent(Integer id) throws StudentNotFoundException {
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException());
    }
}