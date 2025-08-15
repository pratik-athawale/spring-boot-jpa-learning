package com.example.springbootjpa.controller;

import com.example.springbootjpa.dao.StudentCoursesRepo;
import com.example.springbootjpa.dao.StudentInfoRepo;
import com.example.springbootjpa.model.manytomany.StudentCourse;
import com.example.springbootjpa.model.manytomany.StudentInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
public class ManyToManyController {

    @Autowired
    StudentCoursesRepo studentCoursesRepo;

    @Autowired
    StudentInfoRepo studentInfoRepo;

    @PostMapping("course")
    public void addCourse(@RequestBody StudentCourse course) {
        studentCoursesRepo.save(course);
    }

    @PostMapping("student")
    public void addStudent(@RequestBody StudentInfo student) {
        studentInfoRepo.save(student);
    }

    @GetMapping("course")
    public List<StudentCourse> getAllCourses() {
        return studentCoursesRepo.findAll();
    }

    @GetMapping("student")
    public List<StudentInfo> getAllStudents() {
        return studentInfoRepo.findAll();
    }

    @PutMapping("enroll/course/{studentCourseId}/student/{studentId}")
    public void assignCourse(@PathVariable Long studentCourseId, @PathVariable Long studentId) {
        Optional<StudentInfo> studentOptional = studentInfoRepo.findById(studentId);
        Optional<StudentCourse> courseOptional = studentCoursesRepo.findById(studentCourseId);

        if (studentOptional.isPresent() && courseOptional.isPresent()) {
            StudentInfo student = studentOptional.get();
            StudentCourse course = courseOptional.get();

            Set<StudentCourse> coursesSet = student.getCoursesSet();
            if (coursesSet == null) {
                coursesSet = new HashSet<>();
                student.setCoursesSet(coursesSet);
            }

            coursesSet.add(course);

            studentInfoRepo.save(student);
            System.out.println("saved");
        } else {
            System.out.println("invalid data");
        }
    }
}
