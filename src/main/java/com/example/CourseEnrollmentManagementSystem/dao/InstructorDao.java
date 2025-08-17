package com.example.CourseEnrollmentManagementSystem.dao;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CourseEnrollmentManagementSystem.entity.Instructor;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.repository.InstructorRepository;

@Repository
public class InstructorDao {
	@Autowired
	private InstructorRepository instructorRepository;
	
	public Instructor addInstructor(Instructor instructor){
		return instructorRepository.save(instructor);
	}
	public List<Instructor> getAllInstructor(){
		return instructorRepository.findAll();
	}
	public Optional<Instructor> getInstructorById(int id){
		return instructorRepository.findById(id);
	}
	public Instructor updateInstructor(Instructor instructor){
		return instructorRepository.save(instructor);
	}
	public void deletInstructorById(Instructor instructor){
		instructorRepository.delete(instructor);
	}
	public Optional<List<Student>> getStudentByInstrcutorID(int instrcutorId){
		return instructorRepository.getStudentsByInstructorId(instrcutorId);
	}
}
