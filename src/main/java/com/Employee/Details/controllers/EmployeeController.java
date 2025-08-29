package com.Employee.Details.controllers;

import com.Employee.Details.entities.Employee;
import com.Employee.Details.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    private List<Employee> getAllEmployee(){
        return employeeService.getAll();
    }

    @GetMapping("/{id}")
    private Employee getEmployee(@PathVariable Integer id){
        return employeeService.getById();
    }

    @PostMapping
    private void saveEmployee(@RequestBody Employee employee){
        employeeService.saveEmployee(employee);
    }

    @DeleteMapping("/{id}")
    private void deleteEmployee(@PathVariable Integer id){
        employeeService.deleteEmployeeById(id);
    }

    @PutMapping("/{id}")
    private void updateEmployee(@PathVariable Integer id){
        employeeService.updateEmployeeById(id);
    }
}
