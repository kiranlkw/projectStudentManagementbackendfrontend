package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.StudentRepository;
import com.model.Student;


@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository stuRepo;
	
	@Override
	public Student addStudent(Student s) {
		
		return stuRepo.save(s);
	}

	

	/*@Override
	public Optional<Student> getSingleStudent(Long id) {
		 Optional<Student> stu=  stuRepo.findById(id);
		return stu;
		
		
	}*/
	
	
	@Override
	public Student getSingleStudent(Long id) {
		
		Optional<Student> stu=stuRepo.findById(id);
			
		return stu.get();
	}




   
	/*
	@Override
	public Student getSingleStudent(Long id) {
		
	//	Student stu= stuRepo.findById(id).orElse(null);
		Student stu= stuRepo.findById(id).orElseThrow(
			()->	new RuntimeException("Student not found"));
		return stu;
	}

	*/
	
	
	@Override
	public boolean deleteStudent(Long id) {
	
		if(stuRepo.existsById(id))
		{
		 stuRepo.deleteById(id);
		 
		 return true;
		}
		
		return false;
		
	}



	@Override
	public Student updateStudent(Long id, Student s) {
		
		if(stuRepo.existsById(id))
		{
			s.setId(id);
			return stuRepo.save(s);
		}
		return null;
	}



	@Override
	public List<Student> getAllStudent() {
		
		return stuRepo.findAll();
	}
	
	
}
