package com.haifachagwey.hibernatejpademo.dao;

import com.haifachagwey.hibernatejpademo.entity.Student;

import java.util.List;

public interface StudentDAO {

    void save(Student theStudent);

    Student findById(Integer id);

    List<Student> findAll();

    List<Student> findByFirstName(String firstName);

    void update(Student student);

    void delete(Integer id);

    int deleteAll();
}