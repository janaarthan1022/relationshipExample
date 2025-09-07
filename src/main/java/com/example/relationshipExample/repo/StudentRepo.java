package com.example.relationshipExample.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.relationshipExample.domain.Student;

@Transactional
public interface StudentRepo extends JpaRepository<Student, Integer>{

}
