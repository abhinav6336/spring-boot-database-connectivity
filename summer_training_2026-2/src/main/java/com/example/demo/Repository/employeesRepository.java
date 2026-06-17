package com.example.demo.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.employees;

@Repository
public interface employeesRepository extends CrudRepository<employees,Integer>{
}
