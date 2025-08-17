package com.example.CourseEnrollmentManagementSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.CourseEnrollmentManagementSystem.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {
	@Query("select e from Course e where e.instructor.id=:insId")
	public Optional<List<Course>> getCoursesByInstructorId(int insId);
}
