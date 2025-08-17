package com.example.CourseEnrollmentManagementSystem.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.CourseEnrollmentManagementSystem.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>{
	@Query("SELECT e FROM Enrollment e WHERE e.student.id = :studentId")
	public Optional<List<Enrollment>> getEnorllmentsByStudentId(int studentId);
	
	@Query("SELECT e FROM Enrollment e WHERE e.course.id = :courseId")
	public Optional<List<Enrollment>> getEnorllmentsByCourseId(int courseId);

	
}
