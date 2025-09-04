package demo_component.services;

import org.springframework.stereotype.Service;

import demo_component.dao.NotificationRepository;

@Service
public class AppointmentService {

		private NotificationRepository notificationRepository;

		public AppointmentService(NotificationRepository notificationRepository) {
			this.notificationRepository = notificationRepository;
		}
		
		public String hScheduleAppointment(String patient, String date) {
			return notificationRepository.notifyPatient(patient, date);
		}
		
		public String hScheduleAppointmentConfirm(String msg, String date, String doctor) {
			return notificationRepository.notifyPatientConfirm(msg, date, doctor);			
		}
}
