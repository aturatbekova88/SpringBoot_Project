package peaksoft.springboot_project.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot_project.entity.Department;
import peaksoft.springboot_project.entity.Hospital;
import peaksoft.springboot_project.exception.NotFoundException;
import peaksoft.springboot_project.repo.DepartmentRepo;
import peaksoft.springboot_project.repo.HospitalRepo;
import peaksoft.springboot_project.service.DepartmentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepo departmentRepo;
    private final HospitalRepo hospitalRepo;

    @Override
    public List<Department> getAllByHospital(Long hospitalId) {
        return departmentRepo.findAllByHospitalId(hospitalId);
    }

    @Override
    public Department getById(Long id) {
        return departmentRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Department not found"));
    }

    @Override
    public void save(Long hospitalId, Department department) {
        Hospital hospital = hospitalRepo.findById(hospitalId)
                .orElseThrow(() -> new RuntimeException("Hospital not found with id " + hospitalId));

        // Проверка на уникальность имени в рамках одного hospital
        if (departmentRepo.existsByNameAndHospital(department.getName(), hospital)) {
            throw new RuntimeException("Department with this name already exists in the hospital");
        }
        department.setHospital(hospital);
        departmentRepo.save(department);
    }

    @Override
    public void update(Long id, Department department) {
        Department oldDepartment = departmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id " + id));

        if (department.getName() == null) {
            throw new RuntimeException("Department name cannot be null");
        }

        // Проверка уникальности при update
        if (!oldDepartment.getName().equals(department.getName())
                && departmentRepo.existsByNameAndHospital(department.getName(), oldDepartment.getHospital())) {
            throw new RuntimeException("Department with this name already exists in the hospital");
        }

        oldDepartment.setName(department.getName());
        oldDepartment.setHospital(oldDepartment.getHospital()); // hospital не меняется

        departmentRepo.save(oldDepartment);
    }

    @Override
    public void delete(Long id) {
        departmentRepo.deleteById(id);
    }
}
