package com.example.CourseEnrollmentManagementSystem.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.CourseEnrollmentManagementSystem.dao.StudentDao;
import com.example.CourseEnrollmentManagementSystem.dto.ResponseStructure;
import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.exception.IdNotFoundException;

@Service
public class StudentService {
	@Autowired
	private StudentDao studentDao;
	
	public ResponseEntity<ResponseStructure<Student>> addStudent(Student student){
		Student added = studentDao.addStudent(student);
		ResponseStructure<Student> structure = new ResponseStructure<Student>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Add Student successful");
		structure.setData(added);
		return new ResponseEntity<ResponseStructure<Student>>(structure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudent(){
		List<Student> allStudent= studentDao.getAllStudent();
		ResponseStructure<List<Student>> structure = new ResponseStructure<List<Student>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Get successful");
		structure.setData(allStudent);
		return new ResponseEntity<ResponseStructure<List<Student>>>(structure,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Student>> getStudentById(int id){
		Optional<Student> opt = studentDao.getStudentById(id);
		ResponseStructure<Student> structure = new ResponseStructure<Student>();
		if(opt.isPresent()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Student>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("StudentId Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<Student>> updateStudent(Student student){
		Student updated = studentDao.updateStudent(student);
		ResponseStructure<Student> structure = new ResponseStructure<Student>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Update Student successful");
		structure.setData(updated);
		return new ResponseEntity<ResponseStructure<Student>>(structure,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<Student>> deleteStudentById(int id){
		Optional<Student> opt = studentDao.getStudentById(id);
		ResponseStructure<Student> structure = new ResponseStructure<Student>();
		if(opt.isPresent()) {
			studentDao.deleteStudentById(opt.get());
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Delete Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Student>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("StudentId Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Course>>> getCourseByStudentId(int id){
		Optional<List<Course>> opt = studentDao.getCourseByStudentID(id);
		ResponseStructure<List<Course>> structure = new ResponseStructure<List<Course>>();
		if(opt.isPresent()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Get All Courses Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<List<Course>>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("StudentId Not Found in Database ");
		}
	}
	
	
	
	
	
	
	
	
	
}
