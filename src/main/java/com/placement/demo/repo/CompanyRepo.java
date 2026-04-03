package com.placement.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.placement.demo.entity.Company;
import java.util.List;


@Repository
public interface CompanyRepo extends JpaRepository<Company, Long> {
	// to check duplicate registrations 
	Company findByEmail(String email);
	// for company login
	Company findByEmailAndPasswordHash(String email,String passwordHash);
	
	// Find all approved companies (for job postings visible to students)
	List<Company> findByApproved(Boolean approved);
	
	// Find all unapproved companies (admin dashboard to approve)
    List<Company> findByApprovedFalse();
}
