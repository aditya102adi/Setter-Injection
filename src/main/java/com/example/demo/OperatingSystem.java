package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class OperatingSystem {
	
	private String name;
	
	public OperatingSystem() {
		// TODO Auto-generated constructor stub
	}
	
	public void run(String laptopName) {
		System.out.println(name + " is running in " + laptopName);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}
