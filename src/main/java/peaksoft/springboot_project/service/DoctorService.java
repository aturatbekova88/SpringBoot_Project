package peaksoft.springboot_project.service;

import peaksoft.springboot_project.entity.Doctor;

import java.util.List;

public interface DoctorService {
    List<Doctor> getAllByHospital(Long hospitalId);
    List<Doctor> getAllByDepartment(Long departmentId);
    Doctor getById(Long id);
    void save(Long hospitalId, Long departmentId,Doctor doctor);
    void update(Long id, Long departmentId, Doctor doctor);
    void delete(Long id);
}
