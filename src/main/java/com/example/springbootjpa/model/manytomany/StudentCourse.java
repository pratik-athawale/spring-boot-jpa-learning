package com.example.springbootjpa.model.manytomany;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
public class StudentCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentCourseId;
    private String studentCourseName;

    @JsonIgnore
    @ManyToMany(mappedBy = "coursesSet")
    Set<StudentInfo> studentInfoSet = new HashSet<>();
}
