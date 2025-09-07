package com.example.relationshipExample.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Passport {

	@Id
	@GeneratedValue
	private Integer id;
	private String passportNumber;

	public Passport() {
		super();
	}

	public Passport(Integer id, String passportNumber) {
		super();
		this.id = id;
		this.passportNumber = passportNumber;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}

}
