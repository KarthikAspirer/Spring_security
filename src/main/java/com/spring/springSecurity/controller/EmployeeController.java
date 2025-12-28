package com.spring.springSecurity.controller;

import com.spring.springSecurity.entity.Employee;
import com.spring.springSecurity.entity.User;
import com.spring.springSecurity.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService service;


    // CREATE
    @PreAuthorize("hasRole('USER')")
    @PostMapping
  //  http://localhost:8080/employees
    public Employee create(@RequestBody Employee employee) {
        return service.save(employee);
    }

    // READ ALL
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping
    //  http://localhost:8080/employees
    public List<Employee> getAll() {
        return service.findAll();
    }

    // READ BY ID
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/{id}")
    //  http://localhost:8080/employees/1
    public Employee getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // UPDATE
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/{id}")
    //  http://localhost:8080/employees/1
    public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
        return service.update(id, employee);
    }

    // DELETE
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @DeleteMapping("/{id}")
    //  http://localhost:8080/employees/1
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted successfully";
    }
}
