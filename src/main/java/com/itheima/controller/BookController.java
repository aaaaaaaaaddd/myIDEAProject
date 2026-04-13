package com.itheima.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {

    @RequestMapping
    public String getById(){
        System.out.println("springboot is running...2");
        return "springboot is running...2";

    }


}
