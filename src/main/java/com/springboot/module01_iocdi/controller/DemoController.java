package com.springboot.module01_iocdi.controller;

import com.springboot.module01_iocdi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor

public class DemoController {

    private final UserService userService;
    @GetMapping("/test")
    public String test(){
        userService.userRegister();
        return "Success";
    }
}
