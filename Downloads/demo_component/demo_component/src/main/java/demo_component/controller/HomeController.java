package demo_component.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import demo_component.services.LoggerService;

@RestController
public class HomeController {
	
	@Autowired
	private LoggerService loggerService;
	
	@GetMapping("/home123")
	public String home() {
		
		loggerService.log("Home endpoint was hit");
		return "Welcome to Spring Boot!";
		
	}
}
