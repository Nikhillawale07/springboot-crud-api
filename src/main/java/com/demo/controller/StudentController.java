package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Student;
import com.demo.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService ss;
	
	@GetMapping(value="/")
	public List<Student> m1()
	{
		return ss.findAll();
	}
	
	@GetMapping(value="/findbyid/{id}")
	public Student m2(@PathVariable int id)
	{
		return ss.findById(id);
	}
	
	@GetMapping(value="req3/{percentage}")
	public List<Student> m3(@PathVariable double percentage)
	{
		return ss.findByPercentageLessThan(percentage);
	}
	
	@GetMapping(value="req4/{a}/{b}")
	public List<Student> m4(@PathVariable double a,@PathVariable double b)
	{
		return ss.findByPercentageBetween(a, b);
	}
	
	@GetMapping(value="req5/{a}/{b}")
	public List<Student> m5(@PathVariable double a,@PathVariable double b)
	{
		return ss.findByPercentageNotBetween(a, b);
	}
	
	@GetMapping(value="req6/{name}")
	public List<Student> m6(@PathVariable String name)
	{
		return ss.findByNameContains(name);
	}
	
	@GetMapping(value="req7/{city}")
	public List<Student> m7(@PathVariable String city)
	{
		return ss.findByCityContains(city);
	}
	
	@GetMapping(value="req8/{value}")
	public List<Student> m8(@PathVariable String value)
	{
		return ss.findByAny(value);
	}
	
	@PostMapping(value="/req9")
	public Student m9(@RequestBody Student s)
	{
		return ss.save(s);
	}
	
	@PutMapping(value="/req10")
	public Student m10(@RequestBody Student s)
	{
		return ss.save(s);
	}
	
	@DeleteMapping(value="/req11/{id}")
	public int m11(@PathVariable int id)
	{
		return ss.deleteById(id);
	}

	
	
}
