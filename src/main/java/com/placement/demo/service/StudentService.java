package com.placement.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.placement.demo.entity.Student;
import com.placement.demo.repo.StudentRepo;

@Service
public class StudentService {
	@Autowired
	public StudentRepo studentRepo;
	
	// 1. Register Student 
	public Student registerStudent(Student student) {
		if(studentRepo.findByEmail(student.getEmail())!=null) {
			throw new RuntimeException("Email already exists");
		}
		if(student.getCgpa()<0.0 || student.getCgpa()>10.0) {
			throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0");
		}
		return studentRepo.save(student);
			
	}
	// 2. Login Student
	public Student loginStudent(Student student) {
		Student check=studentRepo.findByEmailAndPasswordHash(student.getEmail(), student.getPasswordHash());
		if(check==null) {
			throw new IllegalArgumentException("Invalid Email or Password");
		}
		return check;
			
	}
	
	// 3. Student Profile
	public Student getStudentProfile(Long id) {
		return studentRepo.findById(id).orElseThrow(
				()->new IllegalArgumentException("Student not found with id: "+id)
		);
		
	}

	// 4. Update Student Profile
	public Student updateStudentProfile(Long id, Student updatedStudent) {
		Student existingStudent = studentRepo.findById(id).orElseThrow(
			() -> new IllegalArgumentException("Student not found with id: " + id)
		);
		existingStudent.setFullName(updatedStudent.getFullName());
		existingStudent.setEmail(updatedStudent.getEmail());
		existingStudent.setPasswordHash(updatedStudent.getPasswordHash());
		existingStudent.setCgpa(updatedStudent.getCgpa());
		existingStudent.setBranch(updatedStudent.getBranch());
		existingStudent.setResumeLink(updatedStudent.getResumeLink());
		existingStudent.setSkills(updatedStudent.getSkills());
		return studentRepo.save(existingStudent);
	}

	// 5. Get All Students
	public List<Student> getAllStudents() {
		return studentRepo.findAll();
	}
	// 6. Get Eligible Students for a Job
	public List<Student> getEligibleStudentsForJob(String branch, double minCgpa) {
		return studentRepo.findByBranchAndCgpaGreaterThanEqual(branch, minCgpa);
	}
	
	
	
	
	
	
	
	
	

	

}
