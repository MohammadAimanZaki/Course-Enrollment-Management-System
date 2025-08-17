package com.example.CourseEnrollmentManagementSystem.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
	 @Query("SELECT e.course FROM Student s JOIN s.enrollments e WHERE s.id = :studentId")
	public Optional<List<Course>> getCourseByStudentID(int studentId);
	 
	 
}
