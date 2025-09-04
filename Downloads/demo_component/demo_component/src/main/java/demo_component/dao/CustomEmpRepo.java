package demo_component.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demo_component.model.Employee3;

@Repository
public interface CustomEmpRepo extends JpaRepository<Employee3, Long> {
	
	List<Employee3> findBydepartment(String Department);
	
	List<Employee3> findByDepartmentOrderBySalaryDesc(String department);

}
