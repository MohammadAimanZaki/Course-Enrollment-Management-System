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
import com.example.CourseEnrollmentManagementSystem.entity.Enrollment;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.service.EnrollmentService;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {
	@Autowired
	private EnrollmentService enrollmentService;
	@PostMapping("/studentid/{sId}/courseid/{cId}")
	public ResponseEntity<ResponseStructure<Enrollment>> addEnrollment(@RequestBody Enrollment enrollment, @PathVariable int sId, @PathVariable int cId){
		return enrollmentService.addEnrollment(enrollment,sId,cId);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getAllEnrollment(){
		return enrollmentService.getAllEnrollment();
	} 
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Enrollment>> getEnrollmentById(@PathVariable int id){
		return enrollmentService.getEnrollmentById(id);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Enrollment>> updateEnrollment(@RequestBody Enrollment enrollment){
		return enrollmentService.updateEnrollment(enrollment);
	}
	@DeleteMapping("/{eId}")
	public ResponseEntity<ResponseStructure<Enrollment>> deleteEnrollmentById(@PathVariable int eId){
		return enrollmentService.deleteEnrollmenytById(eId);
	}
	@GetMapping("/sid/{studentId}")
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentByStudentId(@PathVariable int studentId){
		return enrollmentService.getEnrollmentsByStudentId(studentId);
	}
	@GetMapping("/cid/{courseId}")
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentByCourseId(@PathVariable int courseId){
		return enrollmentService.getEnrollmentsByCourseId(courseId);
	}
	
}
