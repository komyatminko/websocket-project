package com.startinpoint.proj.websocket.utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.startinpoint.proj.websocket.model.Employee;
import com.startinpoint.proj.websocket.service.EmployeeService;

@Service
public class EmployeeUtils {
	
	@Autowired
	EmployeeService employeeService;
	
	DateUtils dateUtils = new DateUtils();

	public void prepareToShowList(Model model, Date currentDate) {
		List<Employee> employees = employeeService.getAllEmployees();
		List<Map<String, Object>> employeeData = new ArrayList<>();

		for (Employee emp : employees) {
			Map<String, Object> row = new HashMap<>();
			Date joinDate = dateUtils.stringToDate(emp.getJoinDate());
			int serveDuration = dateUtils.calServingDuration(joinDate, currentDate);

			// check current employee is active or not
			boolean isActive = emp.isActive();

			row.put("emp", emp);
			row.put("active", isActive);
			row.put("status", this.checkStatus(serveDuration));
			employeeData.add(row);
		}

		model.addAttribute("employeeData", employeeData);
	}
	
	private String checkStatus(int servingYears) {
		System.out.println("Serve years to check employee's status ... " + servingYears);
		String status;
		if (servingYears > 5)
			status = "EXCELLENT!";
		else if (servingYears >= 3)
			status = "AWESOME!";
		else if (servingYears > 1)
			status = "GOOD!";
		else if (servingYears <= 1)
			status = "NORMAL!";
		else
			status = "WELCOME ..";
		System.out.println("Employee's status after checking ... " + status);
		return status;
	}
	
}
