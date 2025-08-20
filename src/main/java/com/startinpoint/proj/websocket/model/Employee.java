package com.startinpoint.proj.websocket.model;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int employeeId;

	private String name;
	
	private String password;

	private String gender;

	@Enumerated(EnumType.STRING)
	private Position position;

	private String dob;

	private int age;

	private String joinDate;

	private int serveYear;

	private boolean isActive;

}
