package peaksoft.springboot_project.service;

import peaksoft.springboot_project.entity.Hospital;

import java.util.List;

public interface HospitalService {
    List<Hospital> getAll();
    Hospital getById(Long id);
    void save(Hospital hospital);
    void update(Long id, Hospital hospital);
    void delete(Long id);
    int countDoctors(Long hospitalId);
    int countPatients(Long hospitalId);
}
