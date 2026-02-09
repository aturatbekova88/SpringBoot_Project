package peaksoft.springboot_project.service;

import peaksoft.springboot_project.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllByHospital(Long hospitalId);
    Department getById(Long id);
    void save(Long hospitalId, Department department);
    void update(Long id, Department department);
    void delete(Long id);
}
