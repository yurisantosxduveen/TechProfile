package com.techprofile.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloworld {

    @GetMapping("hello")
    public String getHello() {
        return("Hello World!");
    }

    @GetMapping("diego")
    public String diego() {
        return ("Diego");
    }

}