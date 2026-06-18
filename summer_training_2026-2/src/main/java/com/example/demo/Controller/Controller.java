package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.employees;
import com.example.demo.Entity.student;
import com.example.demo.Service.employeesService;
import com.example.demo.Service.studentService;

@RestController
public class Controller {
	@Autowired
	studentService stusrev;
	@Autowired
	employeesService emprev;

	@GetMapping("/showrecords")
	public Iterable<student> showrecord(){
		return stusrev.showall();
	}
	@GetMapping("/showbyrollno")
	public String showbyid(@RequestParam int rollno){
		String res="";
		Optional<student> rec = stusrev.showbyId(rollno);
		if(rec.isPresent()) {
			student  s = rec.get();
			res+="Roll Number : "+s.getRollno()+"<br>";
			res+="Name : "+s.getName()+"<br>";
			res+="Course : "+s.getCourse()+"<br>";
			res+="Branch : "+s.getBranch();
		}
		return res;
	}
	@GetMapping("/deletebyrollno")
	public Iterable<student> deleteById(@RequestParam int rollno) {
		stusrev.deleteRecord(rollno);
		return stusrev.showall();
	}
	@GetMapping("/showemployees")
	public Iterable<employees> showemployees(){
		return emprev.showAll();
	}
	@PostMapping("/saveStudent")
	public Iterable<student> save(@RequestParam String name ,@RequestParam String course,@RequestParam String branch) {
		student s = new student(name,course,branch);
		stusrev.save(s);
		return stusrev.showall();
	}
	@PutMapping("/update")
	public Iterable<student> update(@RequestParam String name,@RequestParam String course , @RequestParam String branch){
		student s = new student(name,course,branch);
		stusrev.updatedata(s);
		return stusrev.showall();
	}
	@GetMapping("/searchbyname/{name}")
	public List<student> searchbyname(@PathVariable String name){
		return stusrev.findByname(name);
	}
	@GetMapping("/searchbycourse/{course}")
	public List<student> searchbycourse(@PathVariable String course){
		return stusrev.findBycourse(course);
	}
	@GetMapping("/test")
	public String test() {
		return "working!!!";
	}
	}
