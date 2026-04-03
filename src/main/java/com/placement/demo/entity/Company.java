package com.placement.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Company {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
@NotBlank(message = "Company name is required")
private String companyName;
@NotBlank(message = "Email is required")
@Email
@Column(unique = true)
private String email;
@NotBlank(message = "Password is required")
private String passwordHash;
@NotBlank(message = "Industry is required")
private String industry;
@NotBlank(message = "Location is required")
private String location;
private String description;
private String website;
private Boolean approved=false;
public long getId() {
	return id;
}

public void setId(long id) {
	this.id = id;
}

public String getCompanyName() {
	return companyName;
}

public void setCompanyName(String companyName) {
	this.companyName = companyName;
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

public String getIndustry() {
	return industry;
}

public void setIndustry(String industry) {
	this.industry = industry;
}

public String getLocation() {
	return location;
}

public void setLocation(String location) {
	this.location = location;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}

public String getWebsite() {
	return website;
}

public void setWebsite(String website) {
	this.website = website;
}

public Boolean getApproved() {
	return approved;
}

public void setApproved(Boolean approved) {
	this.approved = approved;
}

public Company() {
	
}


public Company(String companyName, String email, String passwordHash, String industry, 
               String location, String description, String website) {
    this.companyName = companyName;
    this.email = email;
    this.passwordHash = passwordHash;
    this.industry = industry;
    this.location = location;
    this.description = description;
    this.website = website;
    this.approved = false;  // Always false for new registration
}

}