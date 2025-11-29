package com.service;

import java.util.List;
import java.util.Optional;

import com.model.Student;

public interface StudentService {

	public Student addStudent(Student s);
	
	//public Optional<Student> getSingleStudent(Long id);
	public Student getSingleStudent(Long id);
	
	public boolean deleteStudent(Long id);
	
	public Student updateStudent(Long id,Student s);
	
	public List<Student> getAllStudent();
}
