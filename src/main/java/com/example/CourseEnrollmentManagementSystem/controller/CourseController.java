package com.example.CourseEnrollmentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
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
import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {
	@Autowired
	private CourseService courseService;
	
	@PutMapping("/{InsId}")
	public ResponseEntity<ResponseStructure<Course>> addCourse(@RequestBody Course course, @PathVariable int InsId){
		return courseService.addCourse(course,InsId);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Course>>> getAllCourse(){
		return courseService.getAllCourse();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Course>> getCourseById(@PathVariable int id){
		return courseService.getCourseById(id);
	}
	@PostMapping
	public ResponseEntity<ResponseStructure<Course>> updateCourse(@RequestBody Course course){
		return courseService.updateCourse(course);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Course>> deleteCourse(@PathVariable int id){
		return courseService.deleteCourseById(id);
	}
	@GetMapping("/instid/{instId}")
	public ResponseEntity<ResponseStructure<List<Course>>> getCoursesByInstructorId(@PathVariable int instId){
		return courseService.getCoursesByInstructorId(instId);
	}
}
