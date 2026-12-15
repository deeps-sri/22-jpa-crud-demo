package com.deeps.springboot.jpa.dao;

import java.util.List;

import com.deeps.springboot.jpa.entity.Employee;

public interface EmployeeDAO {
	
	public List<Employee> findAll();
	
	public Employee findById(int id1);
	
	public void save(Employee emp);
	
	public void deleteById(int id1);

}
