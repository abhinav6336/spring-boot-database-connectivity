package com.example.demo.Service;

import java.awt.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.student;
import com.example.demo.Repository.studentRepository;

@Service
public class studentService {
	@Autowired
	studentRepository sturepo;
	
	public Iterable<student> showall() {
		return sturepo.findAll();
	}
	public Optional<student> showbyId(int id){
		return sturepo.findById(id);
	}
	public void save(student s) {
		sturepo.save(s);
	}
	public void deleteRecord(int id) {
		sturepo.deleteById(id);
	}
	public void updatedata(student s) {
		sturepo.save(s);
	}
	public java.util.List<student> findByname(String name){
		return sturepo.findByname(name);
	}
	public java.util.List<student> findBycourse(String course){
		return sturepo.findBycourse(course);
	}
}
