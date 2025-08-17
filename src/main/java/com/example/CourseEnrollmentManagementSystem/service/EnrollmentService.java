package com.example.CourseEnrollmentManagementSystem.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.CourseEnrollmentManagementSystem.dao.CourseDao;
import com.example.CourseEnrollmentManagementSystem.dao.EnrollmentDao;
import com.example.CourseEnrollmentManagementSystem.dao.StudentDao;
import com.example.CourseEnrollmentManagementSystem.dto.ResponseStructure;
import com.example.CourseEnrollmentManagementSystem.entity.Course;
import com.example.CourseEnrollmentManagementSystem.entity.Enrollment;
import com.example.CourseEnrollmentManagementSystem.entity.Student;
import com.example.CourseEnrollmentManagementSystem.exception.IdNotFoundException;
 
@Service
public class EnrollmentService {
	@Autowired
	private EnrollmentDao enrollmentDao;
	@Autowired
	private StudentDao studentDao;
	@Autowired
	private CourseDao courseDao;
	
	public ResponseEntity<ResponseStructure<Enrollment>> addEnrollment(Enrollment enrollment, int sId, int cId){
		Optional<Student> opt1 = studentDao.getStudentById(sId);
		Optional<Course> opt2 = courseDao.getCourseById(cId);
		if(opt1.isPresent()&&opt2.isPresent()) {
			enrollment.setStudent(opt1.get()); //save studentID
			enrollment.setCourse(opt2.get()); //save courseId
			Enrollment added = enrollmentDao.addEnrollment(enrollment);
			ResponseStructure<Enrollment> structure = new ResponseStructure<Enrollment>();
			structure.setStatusCode(HttpStatus.CREATED.value());
			structure.setMessage("Add Student successful");
			structure.setData(added);
			return new ResponseEntity<ResponseStructure<Enrollment>>(structure,HttpStatus.CREATED);
		}else {
			throw new IdNotFoundException("StudentId Or CourseId Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getAllEnrollment(){
		List<Enrollment> allEnrollment= enrollmentDao.getAllEnrollment();
		ResponseStructure<List<Enrollment>> structure = new ResponseStructure<List<Enrollment>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Get successful");
		structure.setData(allEnrollment);
		return new ResponseEntity<ResponseStructure<List<Enrollment>>>(structure,HttpStatus.OK);
	}
	 
	public ResponseEntity<ResponseStructure<Enrollment>> getEnrollmentById(int id){ 
		Optional<Enrollment> opt = enrollmentDao.getEnrollmentById(id);
		ResponseStructure<Enrollment> structure = new ResponseStructure<Enrollment>();
		if(opt.isPresent()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Enrollment>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("EnrollmentID Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<Enrollment>> updateEnrollment(Enrollment enrollment){
		Enrollment updated = enrollmentDao.updateEnrollment(enrollment);
		ResponseStructure<Enrollment> structure = new ResponseStructure<Enrollment>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Update Student successful");
		structure.setData(updated);
		return new ResponseEntity<ResponseStructure<Enrollment>>(structure,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<Enrollment>> deleteEnrollmenytById(int id){
		Optional<Enrollment> opt = enrollmentDao.getEnrollmentById(id);
		ResponseStructure<Enrollment> structure = new ResponseStructure<Enrollment>();
		if(opt.isPresent()) {
			enrollmentDao.deleteEnrollmentById(opt.get());
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Delete Successful");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Enrollment>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("EnrollmentID Not Found in Database ");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentsByStudentId(int sId){
		Optional<List<Enrollment>> opt = enrollmentDao.getEnrollmentsByStudentId(sId);
		ResponseStructure<List<Enrollment>> structure = new ResponseStructure<List<Enrollment>>();
		if(opt.isPresent() && !opt.get().isEmpty()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Get All Enrollments Successful By StudentID");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<List<Enrollment>>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("StudentId Not Found In Database");
		}
	}
	
	
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentsByCourseId(int courseId){
		Optional<List<Enrollment>> opt = enrollmentDao.getEnrollmentsByCourseId(courseId);
		ResponseStructure<List<Enrollment>> structure = new ResponseStructure<List<Enrollment>>();
		if(opt.isPresent() && !opt.get().isEmpty()) {
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Get All Enrollments Successful By CourseID");
			structure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<List<Enrollment>>>(structure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("CourseId Not Found In Database");
		}
	}
	
	
	
	
	
	
	
	
}
