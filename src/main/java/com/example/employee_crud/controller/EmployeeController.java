package com.example.employee_crud.controller;

import com.example.employee_crud.entity.Employee;
import com.example.employee_crud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee saved = service.createEmployee(employee);
        return ResponseEntity.created(URI.create("/employees/" + saved.getId())).body(saved);
    }

    @PostMapping("/bulk")
    public ResponseEntity<Iterable<Employee>> createMultipleEmployees(@RequestBody List<Employee> employees) {
        Iterable<Employee> saved = service.createMultipleEmployees(employees);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Integer id) {
        Optional<Employee> opt = service.getEmployee(id);
        return opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Iterable<Employee>> getAllEmployees() {
        return ResponseEntity.ok(service.getAllEmployees());
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> getEmployeeExists(@PathVariable Integer id) {
        return ResponseEntity.ok(service.employeeExists(id));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getEmployeeCount() {
        return ResponseEntity.ok(service.getEmployeeCount());
    }

}
