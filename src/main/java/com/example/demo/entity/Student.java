package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="students")
public class Student 
{
	
	    @Id
	    private Integer id;

	    private String name;

	    private String gender;

	    private Double marks;

	    private String course;

	    private String email;

	    private Integer age;

	    private String status;

}
