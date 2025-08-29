package com.Employee.Details.controllers;

import com.Employee.Details.entities.Login;
import com.Employee.Details.services.RegAndLogin;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RegAndLogin service;

    @PostMapping("/login")
    public ResponseEntity loginUser(Login login) {

        //lógica de comparar as senhas e gerar o token

        return ResponseEntity.ok("token");
    }

}
