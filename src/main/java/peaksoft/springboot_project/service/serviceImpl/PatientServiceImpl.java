package peaksoft.springboot_project.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot_project.entity.Hospital;
import peaksoft.springboot_project.entity.Patient;
import peaksoft.springboot_project.exception.NotFoundException;
import peaksoft.springboot_project.repo.HospitalRepo;
import peaksoft.springboot_project.repo.PatientRepo;
import peaksoft.springboot_project.service.PatientService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepo patientRepo;
    private final HospitalRepo hospitalRepo;

    @Override
    public List<Patient> getAllByHospital(Long hospitalId) {
        Hospital hospital = hospitalRepo.getById(hospitalId);
        return hospital.getPatients() == null ? new ArrayList<>() : hospital.getPatients();
    }

    @Override
    public Patient getById(Long id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found"));
    }

    @Override
    public void save(Long hospitalId, Patient patient) {
        // 1️⃣ Получаем hospital
        Hospital hospital = hospitalRepo.findById(hospitalId)
                .orElseThrow(() ->
                        new RuntimeException("Hospital not found with id " + hospitalId));
        // 2️⃣ Проверка телефона +996
        if (!patient.getPhoneNumber().startsWith("+996")) {
            throw new RuntimeException("Phone number must start with +996");
        }
        // 3️⃣ Проверка уникальности email
        if (patientRepo.existsByEmail(patient.getEmail())) {
            throw new RuntimeException("Patient with this email already exists");
        }
        // 4️⃣ Назначаем hospital
        patient.setHospital(hospital);
        // 5️⃣ Сохраняем
        patientRepo.save(patient);
    }

    @Override
    public void update(Long id, Patient patient) {
        Patient oldPatient = patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id " + id));

        if (!patient.getPhoneNumber().startsWith("+996")) {
            throw new RuntimeException("Phone number must start with +996");
        }

        if (!oldPatient.getEmail().equals(patient.getEmail())
                && patientRepo.existsByEmail(patient.getEmail())) {
            throw new RuntimeException("Patient with this email already exists");
        }

        oldPatient.setFirstName(patient.getFirstName());
        oldPatient.setLastName(patient.getLastName());
        oldPatient.setPhoneNumber(patient.getPhoneNumber());
        oldPatient.setEmail(patient.getEmail());
        oldPatient.setGender(patient.getGender());

        patientRepo.save(oldPatient);
    }

    @Override
    public void delete(Long id) {
        patientRepo.deleteById(id);
    }
}
