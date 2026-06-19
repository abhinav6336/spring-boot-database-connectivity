package com.example.demo.Controller;

import com.example.demo.SummerTraining20263Application;
import com.example.demo.Component.Student;

import java.awt.List;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class AppController {
	@GetMapping("/home")
	public String home(Model model) {
		model.addAttribute("Name","ABHINAV PRKASH");
		model.addAttribute("Address","Naini");
		model.addAttribute("Qualification","MBBS,MD");
		Student s = new Student(101,"abhinav prakash","Mbbs","pediatrics");
		model.addAttribute("student",s);
		return "home";
	}
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	@GetMapping("/about")
	public String about() {
		return "about";
	}
	@GetMapping("/contact")
	public String contact() {
		return "contact";
	}
	@GetMapping("/home2")
	public String home2(Model model){
		model.addAttribute("usertype","admin");
		java.util.List<Student> records = new ArrayList<>();
		records.add(new Student(101,"abhinav","btech","ai/ml"));
		records.add(new Student(102,"nitin","Mtech","cs"));
		records.add(new Student(103,"komal","btech","ai/ml"));
		records.add(new Student(104,"jatin","Mbbs","pediatrics"));
		records.add(new Student(105,"mahima","bsc","ai/ml"));
		model.addAttribute("records",records);
		return "chatHome";
	}
}
