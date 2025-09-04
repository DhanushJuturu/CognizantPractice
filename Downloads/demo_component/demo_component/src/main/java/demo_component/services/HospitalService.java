package demo_component.services;

import java.util.List;

import org.springframework.stereotype.Service;

import demo_component.dao.HospitalRepository;
import demo_component.model.Hospital;

@Service
public class HospitalService {
	
	private HospitalRepository hospitalRepository;

	public HospitalService(HospitalRepository hospitalRepository) {
		super();
		this.hospitalRepository = hospitalRepository;
	}
	
	public List<Hospital> getAllHospital(){
		
		return hospitalRepository.findAll();
	}
	
	public Hospital getHospitalById(Long id) {
		return hospitalRepository.findById(id).orElse(null);
	}
	
	public Hospital saveHospital(Hospital hospital) {
		return hospitalRepository.save(hospital);
	}
}
