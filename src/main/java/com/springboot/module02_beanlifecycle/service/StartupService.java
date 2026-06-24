package com.springboot.module02_beanlifecycle.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class StartupService {

    public StartupService(){
        System.out.println("Constructor called");
    }

    @PostConstruct // this is created when the bean is created.
    public void init(){
        System.out.println("Bean Created");
        System.out.println(this.hashCode());
    }

    @PreDestroy  // THis will be executed when the bean is destoried.
    public void destory(){
        System.out.println("Bean destoryed");
    }
}
