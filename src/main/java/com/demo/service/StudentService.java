package com.demo.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.demo.model.Student;

public interface StudentService {

	List<Student> findAll();
	Student findById(int id);
	List<Student> findByPercentageLessThan(double percentage);
	List<Student> findByPercentageBetween(double low, double high);
	List<Student> findByPercentageNotBetween(double low, double high);
	List<Student> findByNameContains(String name);
	List<Student> findByCityContains(String city);
	List<Student> findByAny(@Param("value") String value);
	Student save(Student s);
	int deleteById(int id);
	
}
