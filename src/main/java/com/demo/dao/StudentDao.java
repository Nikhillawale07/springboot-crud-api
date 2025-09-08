package com.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.model.Student;


@Repository
public interface StudentDao extends JpaRepository<Student,Integer>{
	
	List<Student> findAll();
	
	Student findById(int id);
	
	List<Student> findByPercentageLessThan(double percentage);
	
	List<Student> findByPercentageBetween(double low, double high);
	
	@Query("FROM Student s WHERE s.percentage NOT BETWEEN :a AND :b")
	List<Student> findByPercentageNotBetween(@Param("a") double low, @Param("b") double high);

	List<Student> findByNameContains(String name);
	
	List<Student> findByCityContains(String city);
	
	@Query(value = "SELECT * FROM student WHERE CAST(id AS CHAR) LIKE %:value% OR name LIKE %:value% OR city LIKE %:value% OR CAST(percentage AS CHAR) LIKE %:value%", nativeQuery = true)
	List<Student> findByAny(@Param("value") String value);
	
	Student save(Student s);//insert and update
	
	@Query(value="delete from student where id=?1",nativeQuery=true)
	@Modifying
	int deleteById(int id);

	
	
	
}
