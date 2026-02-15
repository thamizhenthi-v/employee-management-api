package com.example.employeemanagement.Service;


import com.example.employeemanagement.models.Employee;
import com.example.employeemanagement.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // CREATE & UPDATE
    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    // READ ALL
    public List<Employee> getAll() {
        return repository.findAll();
    }

    // READ BY ID
    public Employee getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }
}

