package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class employees {
	@Id
	int empid;
	String ename,edesign,salary;
	public employees() {
		
	}
	public employees(int empid, String ename, String edesign, String salary) {
		super();
		this.empid = empid;
		this.ename = ename;
		this.edesign = edesign;
		this.salary = salary;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getEdesign() {
		return edesign;
	}
	public void setEdesign(String edesign) {
		this.edesign = edesign;
	}
	public String getSalary() {
		return salary;
	}
	public void setSalary(String salary) {
		this.salary = salary;
	}
	
}
