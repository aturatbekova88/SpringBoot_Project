package peaksoft.springboot_project.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot_project.entity.Department;
import peaksoft.springboot_project.entity.Doctor;
import peaksoft.springboot_project.entity.Hospital;
import peaksoft.springboot_project.exception.NotFoundException;
import peaksoft.springboot_project.repo.DepartmentRepo;
import peaksoft.springboot_project.repo.DoctorRepo;
import peaksoft.springboot_project.repo.HospitalRepo;
import peaksoft.springboot_project.service.DoctorService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepo doctorRepo;
    private final HospitalRepo hospitalRepo;
    private final DepartmentRepo departmentRepo;

    @Override
    public List<Doctor> getAllByHospital(Long hospitalId) {
        return doctorRepo.findAllByHospitalId(hospitalId);
    }

    @Override
    public List<Doctor> getAllByDepartment(Long departmentId) {
        return doctorRepo.findAllByDepartmentId(departmentId);
    }

    @Override
    public Doctor getById(Long id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found"));
    }

    @Override
    public void save(Long hospitalId, Long departmentId, Doctor doctor) {
        // 1️⃣ Получаем hospital
        Hospital hospital = hospitalRepo.findById(hospitalId)
                .orElseThrow(() ->
                        new RuntimeException("Hospital not found with id " + hospitalId));

        // 2️⃣ Получаем department
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() ->
                        new RuntimeException("Department not found with id " + departmentId));

        // 3️⃣ Проверка уникальности email
        if (doctorRepo.existsByEmail(doctor.getEmail())) {
            throw new RuntimeException("Doctor with this email already exists");
        }

        // 4️⃣ Назначение doctor → department и doctor → hospital
        doctor.setDepartment(department);   // assign к department
        doctor.setHospital(hospital);       // assign к hospital

        // 5️⃣ Сохраняем в базу
        doctorRepo.save(doctor);
    }

    @Override
    public void update(Long id, Long departmentId, Doctor doctor) {
        Doctor oldDoctor = doctorRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found with id " + id));

        if (!oldDoctor.getEmail().equals(doctor.getEmail())
                && doctorRepo.existsByEmail(doctor.getEmail())) {
            throw new RuntimeException("Doctor with this email already exists");
        }

        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() ->
                        new RuntimeException("Department not found with id " + departmentId));

        oldDoctor.setFirstName(doctor.getFirstName());
        oldDoctor.setLastName(doctor.getLastName());
        oldDoctor.setPosition(doctor.getPosition());
        oldDoctor.setEmail(doctor.getEmail());

        // ✅ назначаем ТОЛЬКО департамент
        oldDoctor.setDepartment(department);

        doctorRepo.save(oldDoctor);
    }

    @Override
    public void delete(Long id) {
        doctorRepo.deleteById(id);
    }
}
