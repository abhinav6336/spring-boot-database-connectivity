package com.example.demo.Controller;

import com.example.demo.SummerTraining20263Application;
import com.example.demo.Component.Student;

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
}
