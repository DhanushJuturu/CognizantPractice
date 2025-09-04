package demo_component.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import demo_component.dao.Emp2Repo;
import demo_component.model.Employee2;

@RestController
@RequestMapping("/employees2")

public class Employee2Controller {
	
	@Autowired
	private Emp2Repo emp2Repo;
	
	
	@GetMapping("/department/{dept}")
	public List<Employee2> getByDepartment(@PathVariable String dept){
		return emp2Repo.findByDepartment(dept);
		
	}
	
	
	@GetMapping("/salary/{amount}")
	public List<Employee2> getBySalaryGreater(@PathVariable Double amount){
		return emp2Repo.findBySalaryGreaterThan(amount);
		
	}
	
	@GetMapping("/dept-sorted/{dept}")
	public List<Employee2> getDeptSorted(@PathVariable String dept){
		return emp2Repo.findByDepartmentOrderBySalaryDesc(dept);
	}
	
}
