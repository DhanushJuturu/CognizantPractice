package demo_component.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demo_component.model.H_Department;

@Repository
public interface H_DepartmentRepository extends JpaRepository<H_Department, Long> {

}
