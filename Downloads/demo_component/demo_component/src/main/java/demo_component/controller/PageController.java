package demo_component.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
 
@Controller
public class PageController {
 
	@GetMapping("/login")
	public String loginPage() {
	return "login";
	}
	@GetMapping("/home")
	public String home() {
	return "home";
	}
	@GetMapping("/slogin")
	public String handleSomething() {
	    return "slogin.html"; // This should match error.html
	}
	
}
 