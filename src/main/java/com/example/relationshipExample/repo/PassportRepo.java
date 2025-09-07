package com.example.relationshipExample.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.relationshipExample.domain.Passport;

public interface PassportRepo extends JpaRepository<Passport, Integer>{

}
