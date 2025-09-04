package demo_component.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import demo_component.services.EmployeeService;

@RestController
public class EmployeeController {
	
	private EmployeeService employeeService;
	

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping("/employee/name")
	public String getEmployeeName() {
		return employeeService.fetchEmployeeName();
		
	}
	
	@GetMapping("/employee/dept")
	public String getEmployeeDept() {
		return employeeService.fetchEmployeeDept();
		
	}
	
	@GetMapping("/employee/domain")
	public String getEmployeeDomain() {
		return employeeService.fetchEmployeeDomain();
		
	}
	
	
}
