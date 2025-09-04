package demo_component.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import demo_component.dao.PatientRepository;
import demo_component.model.Patient;

@Controller
@RequestMapping("/patients")
public class PatientController {
	
	private PatientRepository repo;

	public PatientController(PatientRepository repo) {
		this.repo = repo;
	}
	
	@GetMapping
	public String listPatients(Model model) {
		model.addAttribute("patients", repo.findAll());
		return "patients";
		
	}
	
	@GetMapping("/new")
	public String showNewPatientForm(Model model) {
		model.addAttribute("patient", new Patient());
		return "new_patient";
	}
	
	@PostMapping
	public String savePatient(@ModelAttribute Patient patient) {
		
		repo.save(patient);
		return "redirect:/patients" ;
	}
	
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
		Patient patient = repo.findById(id).orElseThrow( () -> new
				IllegalArgumentException("Invalid ID") );
		model.addAttribute("patient",patient);
		return "update_patient";
	}
	
	@PostMapping("/update/{id}")
	public String updatePatient(@PathVariable Long id, @ModelAttribute Patient patient) {
		
		patient.setId(id);
		repo.save(patient);
		return "redirect:/patients";
	}
	
	@GetMapping("/delete/{id}")
	public String deletePatient(@PathVariable Long id) {
		
		repo.deleteById(id);
		return "redirect:/patients";
	}
	
	
}
