package com.placement.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.placement.demo.entity.Company;
import com.placement.demo.repo.CompanyRepo;

@Service
public class CompanyService {
	@Autowired
	private CompanyRepo companyRepo;
	
	// register a company, if email already exists, throw an exception
	public Company registerCompany(Company company){
		Company existingCompany = companyRepo.findByEmail(company.getEmail());
		if (existingCompany != null) {
			throw new IllegalArgumentException("Email already exists");
		}
		//if email is blank or null, throw an exception
		if (company.getEmail() == null || company.getEmail().isBlank()) {
			throw new IllegalArgumentException("Email cannot be blank");
		}
		return companyRepo.save(company);
	}

	// Login a company, if email or password is incorrect, throw an exception
	public Company loginCompany (Company company) {
		Company found=companyRepo.findByEmailAndPasswordHash(company.getEmail(), company.getPasswordHash());
		if(found==null) {
			throw new IllegalArgumentException("Invalid Email or Password");
		}
		  if (!found.getApproved()) {
	            throw new IllegalArgumentException("Your company is not approved yet. Contact admin.");
	        }
		  return found;
		
	}
	
	// get company profile by id 
	public Company getCompanyProfile(Long id) {
		return companyRepo.findById(id)
				.orElseThrow(
						()-> new IllegalArgumentException("Company not found");
						);
	}
	
	
	// Update company profile
	
	
}
