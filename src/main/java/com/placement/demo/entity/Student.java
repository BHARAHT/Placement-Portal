package com.placement.demo.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank
	private String fullName;
	@NotBlank
	@Email(message = "Invalid Email format")
	@Column(unique = true)
	private String email;
	@NotBlank
	private String passwordHash;
	@DecimalMin(value = "0.0",inclusive = true)
	@DecimalMax(value = "10.0",inclusive = true)
	private double cgpa;
	@NotBlank
	private String branch;
	private String resumeLink;
	private String skills;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}
	public double getCgpa() {
		return cgpa;
	}
	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getResumeLink() {
		return resumeLink;
	}
	public void setResumeLink(String resumeLink) {
		this.resumeLink = resumeLink;
	}
	public String getSkills() {
		return skills;
	}
	public void setSkills(String skills) {
		this.skills = skills;
	}
	public Student() {
		
	}
	public Student(String fullName, String email, String passwordHash, double cgpa, String branch, String resumeLink,
			String skills) {
		this.fullName = fullName;
		this.email = email;
		this.passwordHash = passwordHash;
		this.cgpa = cgpa;
		this.branch = branch;
		this.resumeLink = resumeLink;
		this.skills = skills;
	}
	public Student (Long id,String fullName,String email,String passwordHash){
		this.id=id;
		this.fullName=fullName;
		this.email=email;
		this.passwordHash=passwordHash;
	}

}
