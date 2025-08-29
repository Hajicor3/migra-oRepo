package com.Employee.Details.controllers;

import com.Employee.Details.entities.Department;
import com.Employee.Details.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//coloquei api/values pq no repo tinha essa notation.
@RequestMapping(value = "api/values")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public List<Department> getDepartment(){
        return departmentService.getAllDataDepartment();
    }

    @GetMapping("/{id}")
    public Department getDepartment(@PathVariable Integer id){
        return departmentService.getDataDepartment(id);
    }

    @PostMapping
    public void registerDepartment(@RequestBody Department department){
        departmentService.saveDepartment(department);
    }

    @PutMapping("/{id}")
    public void updateDepartment(@PathVariable Integer id, @RequestBody Department department){
        departmentService.updateDepartmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Integer id){
        departmentService.deleteDepartmentById(id);
    }
}
