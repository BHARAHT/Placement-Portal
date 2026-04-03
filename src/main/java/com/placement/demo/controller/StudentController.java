package com.placement.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.placement.demo.entity.Student;
import com.placement.demo.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	public StudentService studentService;

	@PostMapping("/register")
	public ResponseEntity<?> registerStudent(@RequestBody Student student){
			Student created =studentService.registerStudent(student);
			return ResponseEntity.ok(created);
			}
	@PostMapping("/login")
	public ResponseEntity<?> loginStudent(@RequestBody Student student){
		Student loggedin = studentService.loginStudent(student);
		return ResponseEntity.ok(loggedin);
	}
	@GetMapping("/profile/{id}")
	public ResponseEntity<?> getStudentProfile(@PathVariable Long id){
		Student student = studentService.getStudentProfile(id);
		return ResponseEntity.ok(student);
	}
	// Update student profile
	@PutMapping("/profile/{id}")
	public ResponseEntity<?> updateStudentProfile(@PathVariable Long id ,@Valid @RequestBody Student updatedStudent){
		Student student =studentService.updateStudentProfile(id, updatedStudent);
		return ResponseEntity.ok(student);
	}
	// eligible cgpa student list 
	@GetMapping("/eligible")
	public ResponseEntity<List<Student>> getEligibleStudents(@RequestParam String branch,@RequestParam double minCgpa){
		List<Student> eligible=studentService.getEligibleStudentsForJob(branch, minCgpa);
		return ResponseEntity.ok(eligible);
	}
	@GetMapping("/allstudents")
	public ResponseEntity<?> getAllStudents(){
		List<Student> allStudents=studentService.getAllStudents();
		return ResponseEntity.ok(allStudents);
	}
			
}


	