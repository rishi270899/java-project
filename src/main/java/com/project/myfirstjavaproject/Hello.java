package com.project.myfirstjavaproject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("rishi")
    public String sayHello(){
        return "Hello rishi";
    }

    @GetMapping("*")
    public String sayHello2(){
        return "Page not found";
    }
}
