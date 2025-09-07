package com.example.relationshipExample.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.relationshipExample.domain.Student;
import com.example.relationshipExample.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@GetMapping("/students")
	public List<Student> listAllStudents() {
		return service.listAllStudents();
	}
	
	@PostMapping("/students")
	public ResponseEntity createStudent(@RequestBody Student student) {
		Student saved = service.createStudent(student);
	    return ResponseEntity.ok(saved);
	}

}
