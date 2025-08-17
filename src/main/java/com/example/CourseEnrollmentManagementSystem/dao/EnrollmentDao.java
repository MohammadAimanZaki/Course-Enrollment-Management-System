package com.example.CourseEnrollmentManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CourseEnrollmentManagementSystem.entity.Enrollment;
import com.example.CourseEnrollmentManagementSystem.repository.EnrollmentRepository;
@Repository
public class EnrollmentDao {
	@Autowired
	private EnrollmentRepository enrollmentRepository;
	public Enrollment addEnrollment(Enrollment enrollment) {
		return enrollmentRepository.save(enrollment);
	}
	public List<Enrollment> getAllEnrollment(){
		return enrollmentRepository.findAll();
	}
	public Optional<Enrollment> getEnrollmentById(int id){
		return enrollmentRepository.findById(id);
	}
	public Enrollment updateEnrollment(Enrollment enrollment){
		return enrollmentRepository.save(enrollment);
	}
	public void deleteEnrollmentById(Enrollment enrollment){
		enrollmentRepository.delete(enrollment);
	}
	public Optional<List<Enrollment>> getEnrollmentsByStudentId(int studentId){
		return enrollmentRepository.getEnorllmentsByStudentId(studentId);
	}
	public Optional<List<Enrollment>> getEnrollmentsByCourseId(int courseId){
		return enrollmentRepository.getEnorllmentsByCourseId(courseId);
	}
}
