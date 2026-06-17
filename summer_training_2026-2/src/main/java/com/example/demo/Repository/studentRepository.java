package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.student;

@Repository
public interface studentRepository extends CrudRepository<student,Integer> {
	List<student> findByname(String name);
	List<student> findBycourse(String course);
}
