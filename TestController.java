package com.exceptiondemo.controller;

import com.exceptiondemo.exception.ResourceNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/notfound/{id}")
    public String getResource(@PathVariable int id){
        if (id != 1){
           throw new ResourceNotFoundException("Resource not found with id: " + id);
        }
        return "Resource Found";
    }
}
