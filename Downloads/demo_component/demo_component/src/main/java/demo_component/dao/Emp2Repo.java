package demo_component.dao;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import demo_component.model.Employee2;
@EnableJpaRepositories
public interface Emp2Repo extends JpaRepository<Employee2, Long> {
	
	
	List<Employee2> findByDepartment(String department);
	
	List<Employee2> findBySalaryGreaterThan(Double salary);
	
	List<Employee2> findAll(Sort sort);
	
	//@Query("SELECT e FROM Employee2 e WHERE e.department = :department ORDER BY e.salary DESC")
	List<Employee2> findByDepartmentOrderBySalaryDesc(String department);

}
