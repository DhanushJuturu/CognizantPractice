package demo_component.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demo_component.model.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Long> {

}
