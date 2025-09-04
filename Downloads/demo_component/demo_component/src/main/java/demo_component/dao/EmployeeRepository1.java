package demo_component.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import demo_component.model.Employee;

public interface EmployeeRepository1 extends JpaRepository<Employee, Long> {

}
