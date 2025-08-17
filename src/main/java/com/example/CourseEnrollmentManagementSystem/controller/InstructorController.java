package com.example.CourseEnrollmentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseEnrollmentManagementSystem.dto.ResponseStructure;
import com.example.CourseEnrollmentManagementSystem.entity.Instructor;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.service.InstructorService;

@RestController
@RequestMapping("/instructor")
public class InstructorController {
	@Autowired
	private InstructorService instructorService; 
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Instructor>> addInstructor(@RequestBody Instructor instructor){
		return instructorService.addInstructor(instructor);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Instructor>>> getAllInstructor(){
		return instructorService.getAllInstructor();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Instructor>> getInstructorById(@PathVariable int id){
		return instructorService.getInstructorById(id);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Instructor>> updateInstructor(@RequestBody Instructor instructor){
		return instructorService.updateInstructor(instructor);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Instructor>> deleteStudCourse(@PathVariable int id){
		return instructorService.deleteInstructorById(id);
	}
	@GetMapping("/insid/{Insid}")
	public ResponseEntity<ResponseStructure<List<Student>>> getStudentByInstructorId(@PathVariable int Insid){
		return instructorService.getstudentByInstrcutorId(Insid);
	}
}
