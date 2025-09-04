package demo_component.dao;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {
	
	public String getEmployeeName() {
		return "Ram";
		
	}
	
	public String getEmployeeDept() {
		return "IT";
		
	}
	
	public String getEmployeeDomain() {
		return "Management";
		
	}
	
}
