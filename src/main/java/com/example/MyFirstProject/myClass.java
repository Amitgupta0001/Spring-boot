package com.example.MyFirstProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class myClass {

    @GetMapping("hello")
    public String sayHello(){
        return "Hello Amit";
    }

    @GetMapping("hi")
    public String sayHi(){
        return "Hi Amit";
    }

}
