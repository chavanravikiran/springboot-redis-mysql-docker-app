package com.example.redis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import com.example.redis.entity.Student;
import com.example.redis.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Cacheable(value="student", key= "#id")
	public Optional<Student> findByIdIsActive(Long id) {
		System.out.println("fetch from DB..");
		return studentRepository.findById(id);
	}

	public List<Student> findAll() {
		return studentRepository.findAll();
	}
	
	@CacheEvict(value = "student", key = "#id")
	public void inActiveStudent(Long id) {
		System.out.println("fetch from DB..");
		studentRepository.deleteById(id);
    }

	@CachePut(value = "student", key = "#result.id")
	public Student updateStudentDetails(String name, Long age, Long id) {
		System.out.println("fetch from DB..");
		Optional<Student> student = studentRepository.findById(id);
		if(student.get()!=null) {
			student.get().setAge(age);
			student.get().setName(name);
			studentRepository.save(student.get());
		}	
		return student.get();
	}

	@Retryable(
		    value = { Exception.class },
		    maxAttempts = 5,
		    backoff = @Backoff(delay = 3000)
		)
	@CachePut(value = "student", key = "#result.id")
	public Student saveStudentDetails(String name, Long age) {
		System.out.println("fetch from DB..");
		Student s = new Student();
		s.setAge(age);
		s.setName(name);
		studentRepository.save(s);
		return s;
	}
	
	
	
	
}
