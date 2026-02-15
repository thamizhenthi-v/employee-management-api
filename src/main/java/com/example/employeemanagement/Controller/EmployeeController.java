package com.example.employeemanagement.Controller;

import com.example.employeemanagement.models.Employee;
import com.example.employeemanagement.Service.EmployeeService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // CREATE
    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody Employee employee) {
        Employee savedEmployee = service.save(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        List<Employee> employees = service.getAll();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        Employee employee = service.getById(id);

        if (employee == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id,
                                           @RequestBody Employee employee) {

        Employee UpdateEmployee = service.getById(id);
        if (UpdateEmployee == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        employee.setId(id);
        Employee updatedEmployee = service.save(employee);
        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        Employee existingEmployee = service.getById(id);
        if (existingEmployee == null) {
            return new ResponseEntity<>("Employee not found", HttpStatus.NOT_FOUND);
        }

        service.delete(id);
        return new ResponseEntity<>("Employee deleted successfully", HttpStatus.OK);
    }
}




