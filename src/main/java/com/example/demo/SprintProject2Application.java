package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SprintProject2Application {

	public static void main(String[] args) {
		ApplicationContext ioc = SpringApplication.run(SprintProject2Application.class, args);
		
		Laptop laptop = ioc.getBean(Laptop.class);
		OperatingSystem os = ioc.getBean(OperatingSystem.class);
		
		laptop.setName("Asus VivoBook");
		os.setName("Window 11");
		
		laptop.powerOn();
		laptop.start();
		
	}

}
