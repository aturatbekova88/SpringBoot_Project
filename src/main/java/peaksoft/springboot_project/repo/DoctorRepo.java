package peaksoft.springboot_project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.springboot_project.entity.Doctor;

import java.util.List;

@Repository
public interface DoctorRepo extends JpaRepository<Doctor, Long>{
    boolean existsByEmail(String email);
    List<Doctor> findAllByHospitalId(Long hospitalId);
    List<Doctor> findAllByDepartmentId(Long departmentId);
}
