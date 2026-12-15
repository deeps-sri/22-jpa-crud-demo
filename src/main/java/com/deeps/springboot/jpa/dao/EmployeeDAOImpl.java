package com.deeps.springboot.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.deeps.springboot.jpa.entity.Employee;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

	
	private EntityManager entityManager;
	
	@Autowired
	public EmployeeDAOImpl(EntityManager em) {
		entityManager= em;
	}
	
	@Override
	public List<Employee> findAll() {
		Query theq= entityManager.createQuery("from Employee");
		List<Employee> emp= (theq).getResultList();
		return emp;
	}

	@Override
	public Employee findById(int id1) {
		
		Employee e =entityManager.find(Employee.class, id1);
		return e;
	}

	@Override
	public void save(Employee emp) {
		Employee dbemp= entityManager.merge(emp);
		emp.setId(dbemp.getId());;
	
	}

	@Override
	public void deleteById(int id1) {
		Query q= entityManager.createQuery("delete from Employee where id=:employeeId");
		q.setParameter("employeeId", id1);
		q.executeUpdate();
	}

}
