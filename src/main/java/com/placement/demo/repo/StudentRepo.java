package com.placement.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.placement.demo.entity.Student;


@Repository
public interface StudentRepo extends JpaRepository<Student, Long>{

	Student findByEmailAndPasswordHash(String email,String passwordHash);
	Student findByEmail(String email);
	List<Student> findByBranch(String branch);
	List<Student> findByCgpaGreaterThanEqual(Double minCgpa);
	List<Student> findByBranchAndCgpaGreaterThanEqual(String branch, double minCgpa);
	

}
