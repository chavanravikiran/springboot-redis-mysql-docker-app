package com.example.redis.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity(name="student")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student implements Serializable {
	
 
    @Id
//    @SequenceGenerator(name = "student_seq", sequenceName = "student_seq", initialValue = 1, allocationSize = 1)
//	@GeneratedValue(strategy = GenerationType.AUTO, generator = "student_seq")
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
 
    private String name;
    private Long age;
    
}