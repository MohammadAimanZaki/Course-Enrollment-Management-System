package com.example.CourseEnrollmentManagementSystem.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.CourseEnrollmentManagementSystem.dao.CourseDao;
import com.example.CourseEnrollmentManagementSystem.dao.InstructorDao;
import com.example.CourseEnrollmentManagementSystem.dto.ResponseStructure;
import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.entity.Instructor;
import com.example.CourseEnrollmentManagementSystem.exception.IdNotFoundException;

@Service
public class CourseService {
	@Autowired
	private CourseDao courseDao;
	@Autowired
	private InstructorDao instructorDao;
	
	public ResponseEntity<ResponseStructure<Course>> addCourse(Course course, int InsId){
		Optional<Instructor> opt = instructorDao.getInstructorById(InsId);
		if(opt.isPresent()) {
			course.setInstructor(opt.get());
			Course added = courseDao.addCourse(course);
			ResponseStructure<Course> structure = new ResponseStructure<Course>();
			structure.setStatusCode(HttpStatus.CREATED.value());
			structure.setMessage("Add Student successful");
			structure.setData(added);
			return new ResponseEntity<ResponseStructure<Course>>(structure,HttpStatus.CREATED);
		}else {
			throw new IdNotFoundException("Instructor Id Not Found in Database");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<List<Course>>> getAllCourse(){
		List<Course> allCourse= courseDao.getAllCourse();
		ResponseStructure<List<Course>> structure = new ResponseStructure<List<Course>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Get successful");
		structure.setData(allCourse);
		return new ResponseEntity<ResponseStructure<List<Course>>>(structure,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Course>> getCourseById(int id){
		Optional<Course> opt = courseDao.getCourseById(id);
		ResponseStructure<Course> structure = new ResponseStructure<Course>();
		if(opt.isPresent()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Course>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("CourseId Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<Course>> updateCourse(Course course){
		Course updated = courseDao.updateCourse(course);
		ResponseStructure<Course> structure = new ResponseStructure<Course>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Update Student successful");
		structure.setData(updated);
		return new ResponseEntity<ResponseStructure<Course>>(structure,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<Course>> deleteCourseById(int id){
		Optional<Course> opt = courseDao.getCourseById(id);
		ResponseStructure<Course> structure = new ResponseStructure<Course>();
		if(opt.isPresent()) {
			courseDao.deleteCourseById(opt.get());
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Delete Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Course>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("CourseId Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Course>>> getCoursesByInstructorId(int instructorId){
		Optional<List<Course>> opt = courseDao.getCoursesByInstructorId(instructorId);
		ResponseStructure<List<Course>> structure = new ResponseStructure<List<Course>>();
		if(!opt.get().isEmpty()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<List<Course>>>(structure,HttpStatus.OK);
		}else{
			throw new IdNotFoundException("InstructorID Not Found In Database");
		}
	}
}
