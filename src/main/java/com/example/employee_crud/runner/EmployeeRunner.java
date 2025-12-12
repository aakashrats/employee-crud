package com.example.employee_crud.runner;

import com.example.employee_crud.Repository.EmployeeRepository;
import com.example.employee_crud.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class EmployeeRunner implements CommandLineRunner {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== INSERT MULTIPLE EMPLOYEES (saveAll) ===");
        List<Employee> batch = Arrays.asList(
                Employee.builder().name("Rahman").department("IT").salary(45000.0).build(),
                Employee.builder().name("Arjun").department("HR").salary(47000.0).build(),
                Employee.builder().name("Sima").department("Finance").salary(50000.0).build(),
                Employee.builder().name("Neha").department("Support").salary(42000.0).build()
        );

        Iterable<Employee> savedBatch = employeeRepository.saveAll(batch) ;
        int inserted = 0;
        for (Employee e : savedBatch) inserted++;
        System.out.println(inserted + " Employees Inserted Successfully\n");


        System.out.println("=== INSERT SINGLE EMPLOYEE (save) ===");
        Employee single =Employee.builder().name("Vikram").department("IT").salary(55000.0).build();

        Employee savedSingle = employeeRepository.save(single);
        System.out.println("Employee saved with ID: " + savedSingle.getId() + "\n");

        System.out.println("=== FIND BY ID ===");

        Optional<Employee> foundById = employeeRepository.findById(1);
        if (foundById.isPresent()) {
            Employee e = foundById.get();
            System.out.println("Employee: ID=" + e.getId() + ", Name=" + e.getName() +
                    ", Dept=" + e.getDepartment() + ", Salary=" + e.getSalary());
        } else {
            System.out.println("Employee with ID=1 not found");
        }
        System.out.println();

        System.out.println("=== FIND ALL ===");

        Iterable<Employee> all = employeeRepository.findAll();
        for(Employee e : all){
            System.out.println("ID=" + e.getId() + " " + e.getName() + " " + e.getDepartment() + " " + e.getSalary());
        }
        System.out.println();

        System.out.println("=== EXISTS BY ID ===");

        boolean exists = employeeRepository.existsById(3);

        System.out.println("Employee with ID=3 exists: " + exists + "\n");

        System.out.println("=== COUNT ===");
        long total = employeeRepository.count();
        System.out.println("Total Employees: " + total);







    }
}
