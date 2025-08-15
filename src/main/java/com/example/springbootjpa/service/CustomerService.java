package com.example.springbootjpa.service;

import com.example.springbootjpa.dao.CustomerRepo;
import com.example.springbootjpa.model.onetomany.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepo customerRepo;

    public void addCustomer(Customer customer) {
        customerRepo.save(customer);
    }

    public Optional<Customer> getCustomer(int id) {
        return customerRepo.findById(id);
    }
}
