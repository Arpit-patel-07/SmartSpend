package com.example.smartSpend.controller;

import com.example.smartSpend.dtos.LoginRequest;
import com.example.smartSpend.dtos.LoginResponse;
import com.example.smartSpend.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Auth")
public class LoginController {


    @Autowired
    private LoginService loginService;

    @GetMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse = loginService.login(loginRequest);
        return ResponseEntity.ok(loginResponse);
    }
}
