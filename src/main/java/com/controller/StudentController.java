package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.Student;
import com.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService service;
	
	
	@PostMapping("/add")
	public ResponseEntity<Student> addStudent(@RequestBody Student s)
	{
		Student stu=service.addStudent(s);
		return ResponseEntity.status(HttpStatus.CREATED).header("add", "Add successfully").body(stu);
	}
	
	
	@GetMapping("/OneStudent/{id}")
	public ResponseEntity<Student> findOneStudent(@PathVariable Long id)
	{
		 Student stu= service.getSingleStudent(id);
		 return ResponseEntity.status(HttpStatus.FOUND).body(stu);
	}
	
	


	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deletStudent(@PathVariable Long id)
	{
		 boolean del= service.deleteStudent(id);
		 if(del)
		 return ResponseEntity.status(HttpStatus.OK).body("Student deleted successfully");
		 else
			 return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body("Student not deleted ");	 
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student s)
	{
		Student stu=service.updateStudent(id, s);
		if(stu!=null)
		return ResponseEntity.status(HttpStatus.OK).header("updated", "updated successfully").body(stu);
		else
			return ResponseEntity.status(404).build();
	}
	
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Student>> findAllStudent()
	{
		List<Student> stu= service.getAllStudent();
		 return ResponseEntity.status(HttpStatus.FOUND).body(stu);
	}
	
	
	
	
	}
