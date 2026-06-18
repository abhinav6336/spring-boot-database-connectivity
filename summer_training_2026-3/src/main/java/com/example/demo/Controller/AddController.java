package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AddController {
	@GetMapping("/add")
	public String add() {
		return "add";
	}
	@GetMapping("/addmethod")
	public String add(@RequestParam int  first , @RequestParam int second,Model model) {
		int result = first + second;
		model.addAttribute("result",result);
		return "result";
	}
}
