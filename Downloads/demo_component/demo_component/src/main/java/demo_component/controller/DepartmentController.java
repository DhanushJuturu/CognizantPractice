package demo_component.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import demo_component.dao.DepartmentRepo;
import demo_component.dao.EmpRepo;
import demo_component.model.Department;

@Controller
@RequestMapping("/departments")
public class DepartmentController {
	
	@Autowired
	private DepartmentRepo deptrepo;
	@Autowired
	private EmpRepo empRepo;
	
	@GetMapping
	public String listDepartments(Model model) {
		model.addAttribute("departments", deptrepo.findAll());
		return "departments";
	}
	
	@GetMapping("/new")
	public String createDepartmentForm(Model model) {
		model.addAttribute("department", new Department());
		return "department_form";
	}
	
	@PostMapping
	public String saveDepartment(@ModelAttribute Department department) {
		deptrepo.save(department);
		return "redirect:/departments";
	}
}
