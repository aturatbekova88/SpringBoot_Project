package peaksoft.springboot_project.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot_project.entity.*;
import peaksoft.springboot_project.repo.*;
import peaksoft.springboot_project.service.AppointmentService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private  final AppointmentRepo appointmentRepo;
    private final HospitalRepo hospitalRepo;
    private final DepartmentRepo departmentRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;

    @Override
    public List<Appointment> getAll() {
        return appointmentRepo.findAllByOrderByDateDesc();
    }

    @Override
    public List<Appointment> getAllByHospital(Long hospitalId) {
        return appointmentRepo.findAllByHospitalIdOrderByDateDesc(hospitalId);
    }

    @Override
    public List<Appointment> getAllByDepartment(Long departmentId) {
        return appointmentRepo.findAllByDepartmentIdOrderByDateDesc(departmentId);
    }

    @Override
    public Appointment getById(Long id) {
        return appointmentRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found with id " + id));
    }

    @Override
    public void save(Long hospitalId, Long departmentId, Long doctorId, Long patientId, LocalDateTime date) {
        // 1️⃣ Получаем все сущности
        Hospital hospital = hospitalRepo.findById(hospitalId)
                .orElseThrow(() -> new RuntimeException("Hospital not found"));
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        // 2️⃣ Создаем новый Appointment
        Appointment appointment = new Appointment();
        appointment.setDate(date);
        appointment.setHospital(hospital);
        appointment.setDepartment(department);
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        // 3️⃣ Проверка на null и корректность
        validate(appointment);
        // 4️⃣ Сохраняем
        appointmentRepo.save(appointment);
    }

    @Override
    public void update(Long id, Long hospitalId, Long departmentId, Long doctorId, Long patientId, LocalDateTime date) {
        Appointment oldAppointment = appointmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id " + id));

        Hospital hospital = hospitalRepo.findById(hospitalId)
                .orElseThrow(() -> new RuntimeException("Hospital not found with id " + hospitalId));
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id " + departmentId));
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id " + doctorId));
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found with id " + patientId));

        oldAppointment.setHospital(hospital);
        oldAppointment.setDepartment(department);
        oldAppointment.setDoctor(doctor);
        oldAppointment.setPatient(patient);
        oldAppointment.setDate(date);

        validate(oldAppointment);
        appointmentRepo.save(oldAppointment);
    }


    @Override
    public void delete(Long id) {
        appointmentRepo.deleteById(id);
    }

    private void validate(Appointment appointment) {
        if (appointment.getDate() == null) {
            throw new RuntimeException("Appointment date cannot be null");
        }
        if (appointment.getDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Appointment date cannot be in the past");
        }
        if (appointment.getDoctor() == null) {
            throw new RuntimeException("Doctor must be selected");
        }
        if (appointment.getPatient() == null) {
            throw new RuntimeException("Patient must be selected");
        }
        if (appointment.getDepartment() == null) {
            throw new RuntimeException("Department must be selected");
        }
        if (appointment.getHospital() == null) {
            throw new RuntimeException("Hospital must be selected");
        }
    }
}
