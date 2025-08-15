package com.example.springbootjpa.dao;

import com.example.springbootjpa.model.manytomany.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentCoursesRepo extends JpaRepository<StudentCourse, Long> {
}
