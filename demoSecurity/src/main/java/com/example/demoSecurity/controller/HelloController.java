package com.example.demoSecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("hello")
    public String greet(){
        return "hi guys";
    }
    @GetMapping("/")
    public String home(HttpServletRequest request){
        return "welcome to Spring Security"+request.getSession();
    }
}
