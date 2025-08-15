package com.example.springbootjpa.dao;

import com.example.springbootjpa.model.onetomany.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {
}
