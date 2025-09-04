package demo_component.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import demo_component.services.AppointmentService;

@RestController
public class HealthController {
	
	public AppointmentService appointmentService;
	
	@Autowired
	public void setAppointmentService(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}
	
	@GetMapping("/appointmentrequest")
	public String hScheduleAppointment(@RequestParam String patient,@RequestParam String date) {
		return appointmentService.hScheduleAppointment(patient, date);
	}
	
	@GetMapping("/appointmentconfirm")
	public String hScheduleAppointmentConfirm(@RequestParam String msg,@RequestParam String date,@RequestParam String doctor) {
		return appointmentService.hScheduleAppointmentConfirm(msg, date, doctor);			
	}
}
