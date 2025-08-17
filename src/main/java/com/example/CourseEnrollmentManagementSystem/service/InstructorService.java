package com.example.CourseEnrollmentManagementSystem.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.CourseEnrollmentManagementSystem.dao.InstructorDao;
import com.example.CourseEnrollmentManagementSystem.dto.ResponseStructure;
import com.example.CourseEnrollmentManagementSystem.entity.Instructor;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.exception.IdNotFoundException;

@Service
public class InstructorService {
	@Autowired
	private InstructorDao instructorDao;
	
	public ResponseEntity<ResponseStructure<Instructor>> addInstructor(Instructor instructor){
		Instructor added = instructorDao.addInstructor(instructor);
		ResponseStructure<Instructor> structure = new ResponseStructure<Instructor>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Add Instructor successful");
		structure.setData(added);
		return new ResponseEntity<ResponseStructure<Instructor>>(structure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Instructor>>> getAllInstructor(){
		List<Instructor> allInstructor= instructorDao.getAllInstructor();
		ResponseStructure<List<Instructor>> structure = new ResponseStructure<List<Instructor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Get successful");
		structure.setData(allInstructor);
		return new ResponseEntity<ResponseStructure<List<Instructor>>>(structure,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Instructor>> getInstructorById(int id){
		Optional<Instructor> opt = instructorDao.getInstructorById(id);
		ResponseStructure<Instructor> structure = new ResponseStructure<Instructor>();
		if(opt.isPresent()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Instructor>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("InstructorID Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<Instructor>> updateInstructor(Instructor instructor){
		Instructor updated = instructorDao.updateInstructor(instructor);
		ResponseStructure<Instructor> structure = new ResponseStructure<Instructor>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Update Instructor successful");
		structure.setData(updated);
		return new ResponseEntity<ResponseStructure<Instructor>>(structure,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<Instructor>> deleteInstructorById(int id){
		Optional<Instructor> opt = instructorDao.getInstructorById(id);
		ResponseStructure<Instructor> structure = new ResponseStructure<Instructor>();
		if(opt.isPresent()) {
			instructorDao.deletInstructorById(opt.get());
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Delete Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Instructor>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("InstructorID Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Student>>> getstudentByInstrcutorId(int id){
		Optional<List<Student>> opt = instructorDao.getStudentByInstrcutorID(id);
		ResponseStructure<List<Student>> structure = new ResponseStructure<List<Student>>();
		if(opt.isPresent()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Get All Students Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<List<Student>>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("InstructorID Not Found in Database ");
		}
	}
}
