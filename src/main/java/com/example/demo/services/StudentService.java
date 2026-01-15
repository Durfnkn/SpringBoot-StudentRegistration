package com.example.demo.services;

import java.util.List;

import com.example.demo.entity.Student;

public interface StudentService 
{
	Student saveStudent(Student student);

    List<Student> getByGender(String gender);

    List<Student> getByMarks(Double marks);

    List<Student> getByCourse(String course);

    List<Student> getPassedStudents();

}
