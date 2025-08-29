package com.Employee.Details.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Register {

    private String username;
    private String password;
    private Department deptId;
}
