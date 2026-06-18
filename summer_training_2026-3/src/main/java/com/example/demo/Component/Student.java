package com.example.demo.Component;

import org.springframework.stereotype.Component;

@Component
public class Student {
	int rollno;
	String name;
	String course;
	String branch;
	public Student() {}
	public Student(int rollno, String name, String course, String branch) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.course = course;
		this.branch = branch;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	
}
