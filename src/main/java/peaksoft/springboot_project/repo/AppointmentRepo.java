package peaksoft.springboot_project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.springboot_project.entity.Appointment;

import java.util.List;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment, Long> {
    List<Appointment> findAllByOrderByDateDesc();
    List<Appointment> findAllByDepartmentIdOrderByDateDesc(Long departmentId);
    List<Appointment> findAllByHospitalIdOrderByDateDesc(Long hospitalId);
}
