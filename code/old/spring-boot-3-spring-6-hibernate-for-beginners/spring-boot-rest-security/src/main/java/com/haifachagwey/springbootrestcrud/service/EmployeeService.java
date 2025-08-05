package com.haifachagwey.springbootrestcrud.service;

import com.haifachagwey.springbootrestcrud.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int id);

    Employee save(Employee employee);

    void deleteById(int id);
}
