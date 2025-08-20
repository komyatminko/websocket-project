package com.startinpoint.proj.websocket.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.startinpoint.proj.websocket.service.EmployeeService;
import com.startinpoint.proj.websocket.utils.DateUtils;
import com.startinpoint.proj.websocket.utils.EmployeeUtils;


@Controller
@RequestMapping("/employees")
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@Autowired
	EmployeeUtils empUtils;
	
	DateUtils dateUtils = new DateUtils();

	@GetMapping
	public String showList(Model model) {
		Date currentDate = new Date();
		empUtils.prepareToShowList(model, currentDate);
		return "list";
	}
	

}
