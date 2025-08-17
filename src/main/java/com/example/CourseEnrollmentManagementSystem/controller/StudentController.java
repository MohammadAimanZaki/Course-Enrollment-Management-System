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
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentService studentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Student>> addStudent(@RequestBody Student student){
		return studentService.addStudent(student);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudent(){
		return studentService.getAllStudent();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Student>> getStudentById(@PathVariable int id){
		return studentService.getStudentById(id);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Student>> updateStudent(@RequestBody Student student){
		return studentService.updateStudent(student);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Student>> deleteStudentById(@PathVariable int id){
		return studentService.deleteStudentById(id);
	}
	@GetMapping("/course/{sid}")
	public ResponseEntity<ResponseStructure<Student>> getCourseByStudentID(@PathVariable int sid){
		return studentService.getStudentById(sid);
	}
	
	
	
}
