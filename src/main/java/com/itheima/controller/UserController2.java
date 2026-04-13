package com.itheima.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
//@Controller
@RequestMapping("/users2")
public class UserController2 {

//    @RequestMapping(value = "/users2",method =RequestMethod.POST)
//    @ResponseBody
    @PostMapping
    public String save(@RequestBody User user){
        System.out.println("user save...");
        return "user save..."+user.name + user.age;
    }
//    @RequestMapping(value = "/users2/{id}",method = RequestMethod.DELETE)
//    @ResponseBody
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        System.out.println("user delete..." + id);
        return "user delete..." + id;
    }
//    @RequestMapping(value = "/users2",method =  RequestMethod.PUT)
//    @ResponseBody
    @PutMapping
    public String update(@RequestBody User user){
        System.out.println("user update...");
        return "user update...";
    }

    @GetMapping("/{id}")
//    @RequestMapping(value = "/users2/{id}",method = RequestMethod.GET )
//    @ResponseBody
    public String getByid(@PathVariable Integer id){
        System.out.println("getByid...");
        return "getByid...";
    }

//    @RequestMapping(value = "/users2",method = RequestMethod.GET)
//    @ResponseBody
    @GetMapping
    public String getAll(){
        System.out.println("getAll...");
        return "getAll...";
    }



}
