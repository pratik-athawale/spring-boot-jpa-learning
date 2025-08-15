package com.example.springbootjpa.dao;

import com.example.springbootjpa.model.onetoone.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAuthRepo extends JpaRepository<UserAuth, Integer> {
}
