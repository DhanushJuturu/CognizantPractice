package demo_component.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demo_component.model.Emp;

@Repository
public interface EmpRepo extends JpaRepository<Emp, Long> {
	List<Emp>findByDepartmentId(int id);

}
