package peaksoft.springboot_project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.springboot_project.entity.Department;
import peaksoft.springboot_project.entity.Hospital;

import java.util.List;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Long> {
    boolean existsByNameAndHospital(String name, Hospital hospital);
    List<Department> findAllByHospitalId(Long hospitalId);
}
