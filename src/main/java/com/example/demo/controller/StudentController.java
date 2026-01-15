package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.services.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController 
{

    @Autowired
    private StudentService service;

    @PostMapping
    public Student addStudent(@RequestBody Student student)
    {
        return service.saveStudent(student);
    }

    @GetMapping("/gender/{gender}")
    public List<Student> byGender(@PathVariable String gender) 
    {
        return service.getByGender(gender);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> byMarks(@PathVariable Double marks) 
    {
        return service.getByMarks(marks);
    }

    @GetMapping("/course/{course}")
    public List<Student> byCourse(@PathVariable String course)
    {
        return service.getByCourse(course);
    }

    @GetMapping("/passed")
    public List<Student> passedStudents() 
    {
        return service.getPassedStudents();
    }
}

