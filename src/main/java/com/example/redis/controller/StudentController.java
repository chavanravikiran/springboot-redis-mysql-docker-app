package com.example.redis.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.redis.entity.Student;
import com.example.redis.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/student")
@Tag(name = "Student APIs", description = "CRUD operations for Student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("{id}")
	@Operation(summary = "Get student by ID")
	public Optional<Student> getStudent(@PathVariable Long id) {
		return studentService.findByIdIsActive(id);
	}
	
	@GetMapping("/getAllStudent")
	@Operation(summary = "Fetch all Student Records")
	public List<Student> getStudent() {
		return studentService.findAll();
	}
	
	@DeleteMapping("{id}")
	@Operation(summary = "Delete student single Record")
	public String delete(@PathVariable Long id) {
		studentService.inActiveStudent(id);
        return "Deleted Successfully";
    }
	
	@PutMapping("/updateStudent/{id}")
	@Operation(summary = "Update Respective Student Record")
	public Student updateStudent(@RequestParam String name, @RequestParam Long age,@PathVariable Long id) {
		return studentService.updateStudentDetails(name,age,id);
	}
	
	@PostMapping("/saveStudent")
	@Operation(summary = "Save new student")
	public Student saveStudent(@RequestBody Student student) {
		return studentService.saveStudentDetails(student.getName(),student.getAge());
	}
	
}
