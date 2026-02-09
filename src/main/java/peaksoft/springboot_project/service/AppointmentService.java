package peaksoft.springboot_project.service;

import peaksoft.springboot_project.entity.Appointment;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {
    List<Appointment> getAll();
    List<Appointment> getAllByHospital(Long hospitalId);
    List<Appointment> getAllByDepartment(Long departmentId);
    Appointment getById(Long id);
    void save(Long hospitalId, Long departmentId, Long doctorId, Long patientId, LocalDateTime date);
    void update(Long id, Long hospitalId, Long departmentId, Long doctorId, Long patientId, LocalDateTime date);
    void delete(Long id);
}
