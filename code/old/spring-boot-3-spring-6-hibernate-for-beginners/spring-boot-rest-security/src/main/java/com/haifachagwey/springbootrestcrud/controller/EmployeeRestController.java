package com.haifachagwey.springbootrestcrud.controller;


import com.haifachagwey.springbootrestcrud.dao.EmployeeDao;
import com.haifachagwey.springbootrestcrud.dao.EmployeeDaoJpaImpl;
import com.haifachagwey.springbootrestcrud.entity.Employee;
import com.haifachagwey.springbootrestcrud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//@RequestMapping("/employees")
//@RestController
public class EmployeeRestController {

//   private EmployeeService employeeService;
//
//   @Autowired
//    public EmployeeRestController(EmployeeService employeeService) {
//        this.employeeService = employeeService;
//    }
//
//    @GetMapping
//    public List<Employee> findAll(){
//        return employeeService.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public Employee findById(@PathVariable("id") int id) {
//       return employeeService.findById(id);
//    }
//
//    @PostMapping
//    public Employee save(@RequestBody Employee employee) {
//       return employeeService.save(employee);
//    }
//
//    @PutMapping
//    public Employee update(@RequestBody Employee employee) {
//        return employeeService.save(employee);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable("id") int id) {
//       employeeService.deleteById(id);
//    }
}
