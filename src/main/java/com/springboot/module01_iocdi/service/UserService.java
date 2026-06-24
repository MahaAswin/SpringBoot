package com.springboot.module01_iocdi.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public void userRegister(){
        System.out.println("User Registered");
    }
}
