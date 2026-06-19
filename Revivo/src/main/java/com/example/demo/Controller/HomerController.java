package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;

@RestController 
public class HomerController {
	@Autowired
	UserService userrec;
	@GetMapping("/showrecords")
	public Iterable<User> showrecords(){
		return userrec.showrecords();
	}
	@GetMapping("test")
	public String test() {
		return "working!!!";
	}
	@GetMapping("/register")
	public void register(@RequestParam String username,@RequestParam String password ){
		User user = new User(username,password);
		userrec.register(user);
		showrecords();
	}
//	@GetMapping()
}
