package com.mapit.sup.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.dto.LoginReqDto;

@RestController
public class AajiveekamartLoginController {

    @PostMapping(value = "/api/auth/user-login", consumes = "application/json")
    public void swaggerLogin(@RequestBody LoginReqDto req) {
        // This method will NEVER run. Only for Swagger documentation.
    }
}
