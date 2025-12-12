package com.example.employee_crud.service;

import com.example.employee_crud.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    Employee createEmployee(Employee employee);


    Iterable<Employee> createMultipleEmployees(List<Employee> employees);


    Employee updateEmployee(Employee employee);


    Optional<Employee> getEmployee(Integer id);


    Iterable<Employee> getAllEmployees();


    boolean employeeExists(Integer id);


    long getEmployeeCount();



}
