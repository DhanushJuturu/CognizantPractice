package demo_component.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import demo_component.dao.CustomEmpRepo;
import demo_component.model.Employee3;

@Controller
public class Employee3Controller {
	@Autowired
	private CustomEmpRepo empRepo;
	
	@GetMapping("/employees")
	public String getEmployees(Model model) {
		List<Employee3> employees = empRepo.findAll(Sort.by(Sort.Direction.ASC, "name"));
		model.addAttribute("employees", employees);
		return "employees";	
	}
	
	@GetMapping("/employees/department/{dept}")
	public String getEmployeesByDepartment(@PathVariable String dept, Model model) {
		List<Employee3> employees = empRepo.findByDepartmentOrderBySalaryDesc(dept);
		model.addAttribute("employees", employees);
		return "employees";
	}
	
	@PostMapping("employees")
	public String addEmployee(@ModelAttribute Employee3 employee) {
		empRepo.save(employee);
		return "redirect:/employees";
	}
	
	
}
