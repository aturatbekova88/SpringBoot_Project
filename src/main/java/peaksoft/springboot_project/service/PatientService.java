package peaksoft.springboot_project.service;

import peaksoft.springboot_project.entity.Patient;

import java.util.List;

public interface PatientService {
    List<Patient> getAllByHospital(Long hospitalId);
    Patient getById(Long id);
    void save(Long hospitalId, Patient patient);
    void update(Long id, Patient patient);
    void delete(Long id);
}
