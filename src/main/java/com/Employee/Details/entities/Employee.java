package com.Employee.Details.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Employee {

    @Id
    private String EMPID;

    private String name;
    private Integer age;
    private String gender;
    private LocalDate dob;
    private BigDecimal salary;
    private String address;

    @ManyToOne
    private Department deptId;
    private String createdBy;
    private LocalDateTime createdDate;


}
