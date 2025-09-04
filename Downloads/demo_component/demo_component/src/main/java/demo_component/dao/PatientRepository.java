package demo_component.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demo_component.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

}
