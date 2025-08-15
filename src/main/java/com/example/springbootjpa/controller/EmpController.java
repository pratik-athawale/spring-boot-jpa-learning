package com.example.springbootjpa.controller;

import com.example.springbootjpa.model.Emp;
import com.example.springbootjpa.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpController {

    @Autowired
    EmpService empService;

    @PostMapping("emp/")
    public void addEmp(@RequestBody Emp emp){
        System.out.println(emp);
        empService.addEmp(emp);
    }
}
