package peaksoft.springboot_project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.springboot_project.entity.Patient;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Long> {
    boolean existsByEmail(String email);
}
