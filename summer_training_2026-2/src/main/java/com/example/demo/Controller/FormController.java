package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class FormController {
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	@GetMapping("/delete")
	public String delete() {
		return "delete";
	}

}
