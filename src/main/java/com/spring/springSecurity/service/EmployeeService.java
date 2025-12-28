package com.spring.springSecurity.service;

import com.spring.springSecurity.entity.Employee;
import com.spring.springSecurity.entity.User;

import java.util.List;

public interface EmployeeService {
    Employee save(Employee employee);
    List<Employee> findAll();
    Employee findById(Long id);
    Employee update(Long id, Employee emp);
    void delete(Long id);
  //  User saveUser(User user);
}
