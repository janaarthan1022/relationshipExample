package com.example.relationshipExample.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.relationshipExample.domain.Passport;
import com.example.relationshipExample.domain.Student;
import com.example.relationshipExample.repo.PassportRepo;
import com.example.relationshipExample.repo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepo repo;
	
	@Autowired
	private PassportRepo passportRepo;
	
	public List<Student> listAllStudents() {
		return repo.findAll();
	}
	
	public Student createStudent(Student student) {
		return repo.save(student);
	}

}
