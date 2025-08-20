package com.startinpoint.proj.websocket.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.startinpoint.proj.websocket.dao.EmployeeDao;
import com.startinpoint.proj.websocket.model.Employee;


@Service
public class EmployeeService {

	@Autowired
	EmployeeDao employeeDao;

	public List<Employee> getAllEmployees() {
		return employeeDao.findAll();
	}

	public Optional<Employee> getEmployeeById(int id) {
		return employeeDao.findById(id);
	}
	
	public Employee getEmployeesByName(String name){
		return employeeDao.findByName(name);
	}
}
