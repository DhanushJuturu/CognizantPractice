package demo_component.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import demo_component.dao.EmployeeRepository1;
import demo_component.model.Employee;

@RestController
@RequestMapping("/employee_ajax")
public class EmployeeController1 {
	
	private EmployeeRepository1 emprepo;

	public EmployeeController1(EmployeeRepository1 emprepo) {
		super();
		this.emprepo = emprepo;
	}
	
	public EmployeeController1() {
		
	}
	
	
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
		
		return ResponseEntity.ok(emprepo.save(employee));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
	
		return emprepo.findById(id).map(existing -> {
	
				existing.setName(employee.getName());
			
				existing.setDepartment(employee.getDepartment());
			
				return ResponseEntity.ok(emprepo.save(existing));
	
		}).orElse(ResponseEntity.notFound().build());
		 
	}
		
	
}
