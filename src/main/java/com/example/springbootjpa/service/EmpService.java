package com.example.springbootjpa.service;

import com.example.springbootjpa.dao.EmpRepo;
import com.example.springbootjpa.model.Emp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class EmpService {

    @Autowired
    EmpRepo empRepo;

    public void addEmp(Emp emp) {
        empRepo.save(emp);
    }
}