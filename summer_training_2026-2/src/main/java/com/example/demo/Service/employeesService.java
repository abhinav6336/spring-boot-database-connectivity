package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.employees;
import com.example.demo.Repository.employeesRepository;

@Service
public class employeesService {
	@Autowired
	employeesRepository emprec;
	public Iterable<employees> showAll(){
		return emprec.findAll();
	}
}
