package com.spring.springSecurity.service;

import com.spring.springSecurity.entity.Employee;
import com.spring.springSecurity.entity.User;
import com.spring.springSecurity.repository.EmployeeRepository;
import com.spring.springSecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private EmployeeRepository repository;

    @Override
    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> findAll() {
        return repository.findAll();
    }

    @Override
    public Employee findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public Employee update(Long id, Employee emp) {
        Employee existing = findById(id);
        existing.setName(emp.getName());
        existing.setDepartment(emp.getDepartment());
        existing.setSalary(emp.getSalary());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Employee employee =  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        repository.delete(employee);
    }

//    @Override
//    public User saveUser(User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        return userRepository.save(user);
//    }
}
