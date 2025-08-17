package com.example.CourseEnrollmentManagementSystem.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.CourseEnrollmentManagementSystem.entity.Instructor;
import com.example.CourseEnrollmentManagementSystem.entity.Student;

public interface InstructorRepository extends JpaRepository<Instructor, Integer>{
	@Query("SELECT DISTINCT e.student FROM Instructor i JOIN i.courses c JOIN c.enrollments e WHERE i.id = :instructorId")
	public Optional<List<Student>> getStudentsByInstructorId(int instructorId);
}
