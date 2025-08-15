package com.example.springbootjpa.dao;

import com.example.springbootjpa.model.manytomany.StudentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentInfoRepo extends JpaRepository<StudentInfo, Long> {
}
