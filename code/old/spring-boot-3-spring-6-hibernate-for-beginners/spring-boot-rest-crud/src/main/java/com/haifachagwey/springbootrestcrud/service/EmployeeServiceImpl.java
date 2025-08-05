package com.haifachagwey.springbootrestcrud.service;

import com.haifachagwey.springbootrestcrud.entity.Employee;
import com.haifachagwey.springbootrestcrud.newdao.EmployeeNewDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Component:

// @RestController
// @Repository
// @Service

// Best Practice
// Best practice is to apply transactional boundaries at the service layer
// It is the service layer's responsibility to manage transaction boundaries
// For implementation code, apply @Transactional on service methods and remove @Transactional on DAO methods

@Service
public class EmployeeServiceImpl implements EmployeeService {

//
//    private EmployeeDao employeeDao;
//
//    @Autowired
//    public EmployeeServiceImpl(EmployeeDao employeeDao) {
//        this.employeeDao = employeeDao;
//    }
//
//    @Override
//    public List<Employee> findAll(){
//        return employeeDao.findAll();
//    }
//
//    @Override
//    public Employee findById(int id) {
//        Employee employee = employeeDao.findById(id);
//        if (employee == null) {
//            throw new RuntimeException("Employee not found");
//        }
//        return employee;
//    }
//
//    @Override
//    @Transactional
//    public Employee save(Employee employee) {
////        employee.setId(0);
//        return employeeDao.save(employee);
//    }
//
//    @Override
//    @Transactional
//    public void deleteById(int id) {
//        Employee employee = employeeDao.findById(id);
//        if (employee == null) {
//            throw new RuntimeException("Employee not found");
//        }
//        employeeDao.deleteById(id);
//    }

    private EmployeeNewDao employeeNewDao;

    @Autowired
    public EmployeeServiceImpl(EmployeeNewDao employeeNewDao) {
        this.employeeNewDao = employeeNewDao;
    }

    @Override
    public List<Employee> findAll() {
        return employeeNewDao.findAll();
    }

    @Override
    public Employee findById(int id) {
        Optional<Employee> employee = employeeNewDao.findById(id);
        if (employee.isPresent()) {
            return employee.get();
        }
        else {
            throw new RuntimeException("Employee not found");
        }
    }

    @Override
    public Employee save(Employee employee) {
        return employeeNewDao.save(employee);
    }

    @Override
    public void deleteById(int id) {
        employeeNewDao.deleteById(id);
    }


}
