package com.example.CourseEnrollmentManagementSystem.dao;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.repository.CourseRepository;

@Repository
public class CourseDao {
	@Autowired
	private CourseRepository courseRepository;
	
	public Course addCourse(Course course){
		return courseRepository.save(course);
	}
	public List<Course> getAllCourse(){
		return courseRepository.findAll();
	}
	public Optional<Course> getCourseById(int id){
		return courseRepository.findById(id);
	}
	public Course updateCourse(Course course){
		return courseRepository.save(course);
	}
	public void deleteCourseById(Course course){
		courseRepository.delete(course);
	}
	public Optional<List<Course>> getCoursesByInstructorId(int instructorId){
		return courseRepository.getCoursesByInstructorId(instructorId);
	}
}
