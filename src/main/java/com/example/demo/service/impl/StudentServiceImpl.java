package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.services.StudentService;

@Service
public class StudentServiceImpl implements StudentService
{
	private StudentRepository repo;
	
	 public StudentServiceImpl(StudentRepository repo)
	 {
	        this.repo = repo;
	    }

	@Override
	public Student saveStudent(Student student)
	{
		if(student.getMarks()>=75)
		{
			student.setStatus("DISTINCTION");
		}
		else if(student.getMarks()>=40)
		{
			student.setStatus("Pass");
		}
		else
		{
			student.setStatus("Fail");
		}
		
		return repo.save(student);
	}

	@Override
	public List<Student> getByGender(String gender) 
	{
		
		return repo.findByGender(gender);
	}

	@Override
	public List<Student> getByMarks(Double marks)
	{
		
		return repo.findByMarksGreaterThanEqual(marks);
	}

	@Override
	public List<Student> getByCourse(String course) 
	{
		
		return repo.findByCourse(course);
	}

	@Override
	public List<Student> getPassedStudents()
	{
		
		return repo.findByMarksGreaterThanEqual(40.0);
	}

}
