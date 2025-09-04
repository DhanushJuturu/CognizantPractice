package demo_component.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import demo_component.model.Hospital;
import demo_component.services.HospitalService;

@Controller
@RequestMapping("/hospitals")
public class HospitalController {
	
	private HospitalService hospitalService;

	public HospitalController(HospitalService hospitalService) {
		super();
		this.hospitalService = hospitalService;
	}
	
	@GetMapping
	public String listHospitals(Model model) {
		model.addAttribute("hospitals", hospitalService.getAllHospital());
		return "hospital-list";
	}
	
	@GetMapping("/h_new")
	public String newHospitalForm(Model model) {
		model.addAttribute("hospital", new Hospital());
		return "hospital-form";
	}
	
	@PostMapping
	public String saveHospital(@ModelAttribute Hospital hospital) {
		hospitalService.saveHospital(hospital);
		return "redirect:/hospitals";
	}

}
