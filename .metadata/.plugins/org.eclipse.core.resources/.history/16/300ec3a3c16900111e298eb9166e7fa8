package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository userrec;
	@Autowired
	BCryptPasswordEncoder encoder;
	
	public Iterable<User> showrecords(){
		return userrec.findAll();
	}
	public void register(User user) {
		String hashedPassword=encoder.encode(user.getPassword());
		user.setPassword(hashedPassword);
		userrec.save(user);
	}
}
