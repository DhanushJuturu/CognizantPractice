package demo_component.dao;

import org.springframework.stereotype.Component;

@Component
public class NotificationRepository {
	
	public String notifyPatient(String patient, String date) {
		return "Notified " + patient +" about your appointment on "+date;
	}
	
	public String notifyPatientConfirm(String msg, String date, String doctor) {
		return msg+" this is "+doctor+" about appointment on "+date;
	}
	
}
