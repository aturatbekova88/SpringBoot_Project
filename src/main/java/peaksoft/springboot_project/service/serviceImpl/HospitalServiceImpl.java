package peaksoft.springboot_project.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot_project.entity.Hospital;
import peaksoft.springboot_project.repo.HospitalRepo;
import peaksoft.springboot_project.service.HospitalService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepo hospitalRepo;

    @Override
    public List<Hospital> getAll() {
        return hospitalRepo.findAll();
    }

    @Override
    public Hospital getById(Long id) {
        return hospitalRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hospital not found with id " + id));
    }

    @Override
    public void save(Hospital hospital) {
        if (hospital.getName() == null || hospital.getName().isBlank()) {
            throw new RuntimeException("Hospital name cannot be null");
        }
        if (hospital.getAddress() == null || hospital.getAddress().isBlank()) {
            throw new RuntimeException("Hospital address cannot be null");
        }
        hospitalRepo.save(hospital);
    }

    @Override
    public void update(Long id, Hospital hospital) {
        Hospital oldHospital = hospitalRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hospital not found with id " + id));
        if (hospital.getName() == null || hospital.getName().isBlank()) {
            throw new RuntimeException("Hospital name cannot be null");
        }
        if (hospital.getAddress() == null || hospital.getAddress().isBlank()) {
            throw new RuntimeException("Hospital address cannot be null");
        }
        oldHospital.setName(hospital.getName());
        oldHospital.setAddress(hospital.getAddress());
        hospitalRepo.save(oldHospital);
    }

    @Override
    public void delete(Long id) {
        hospitalRepo.deleteById(id);
    }

    @Override
    public int countDoctors(Long hospitalId) {
        Hospital hospital = getById(hospitalId);
        return hospital.getDoctors() == null ? 0 : hospital.getDoctors().size();
    }

    @Override
    public int countPatients(Long hospitalId) {
        Hospital hospital = getById(hospitalId);
        return hospital.getPatients() == null ? 0 : hospital.getPatients().size();
    }
}
