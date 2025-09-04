package demo_component.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo_component.dao.EmployeeRepository;

@Service
public class EmployeeService {
	

	private EmployeeRepository employeeRepository;
	
	@Autowired
	public void setEmployeeRepository(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	public String fetchEmployeeName() {
		return employeeRepository.getEmployeeName();
	}
	
	public String fetchEmployeeDept() {
		return employeeRepository.getEmployeeDept();
	}
	
	public String fetchEmployeeDomain() {
		return employeeRepository.getEmployeeDomain();
	}
	
}
