package com.example.CourseEnrollmentManagementSystem.dao;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.repository.StudentRepository;

@Repository
public class StudentDao {
	@Autowired
	private StudentRepository studentRepository;
	
	public Student addStudent(Student student){
		return studentRepository.save(student);
	}
	public List<Student> getAllStudent(){
		return studentRepository.findAll();
	}
	public Optional<Student> getStudentById(int id){
		return studentRepository.findById(id);
	}
	public Student updateStudent(Student student){
		return studentRepository.save(student);
	}
	public void deleteStudentById(Student student){
		studentRepository.delete(student);
	}
	public Optional<List<Course>> getCourseByStudentID(int studentId){
		return studentRepository.getCourseByStudentID(studentId);
	}
	
	
}
