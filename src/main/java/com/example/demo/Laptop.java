package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Laptop {
	
	private String name;
	
	private OperatingSystem os;
	
	public Laptop() {
		// TODO Auto-generated constructor stub
	}
	
	public void powerOn() {
		System.out.println(name + " is Starting");
	}
	
	public void start() {
		os.run(name);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public OperatingSystem getOs() {
		return os;
	}
	
	@Autowired
	public void setOs(OperatingSystem os) {
		this.os = os;
	}

}
