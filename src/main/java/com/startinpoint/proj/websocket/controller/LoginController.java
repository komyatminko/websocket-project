package com.startinpoint.proj.websocket.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.startinpoint.proj.websocket.model.Credentials;
import com.startinpoint.proj.websocket.model.Employee;
import com.startinpoint.proj.websocket.service.EmployeeService;
import com.startinpoint.proj.websocket.utils.EmployeeUtils;

import jakarta.servlet.http.HttpServletRequest;


@Controller
public class LoginController {
	
	@Autowired
	EmployeeService empService;
	
	@Autowired
	EmployeeUtils empUtils;
	
	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("credentails", new Credentials());
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@ModelAttribute Credentials credentials, Model model, HttpServletRequest request) {
		
		String name  = credentials.getName();
		String password = credentials.getPassword();
		
		if(name != null && password != null) {
			Employee employee = this.empService.getEmployeesByName(name);
			System.out.println("password : " + password);
			request.getSession().setAttribute("employee", employee);
				System.out.println("name : " + employee.getName() + " | " + employee.getPassword());
				if(employee.getPassword().trim().equals(password.trim())) {
					Date currentDate = new Date();
					empUtils.prepareToShowList(model, currentDate);
					return "list";
				}
		}
		return "error";
	}

}
