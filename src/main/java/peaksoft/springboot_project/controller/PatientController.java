package peaksoft.springboot_project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot_project.entity.Patient;
import peaksoft.springboot_project.service.HospitalService;
import peaksoft.springboot_project.service.PatientService;

import java.util.List;

@Controller
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final HospitalService hospitalService;

    // Список пациентов
    @GetMapping("/{hospitalId}")
    public String getAllPatients(@PathVariable Long hospitalId, Model model) {
        List<Patient> patients = patientService.getAllByHospital(hospitalId);
        model.addAttribute("patients", patients);
        model.addAttribute("hospitalId", hospitalId);
        return "listPatient";
    }

    // Форма для создания нового пациента
    @GetMapping("/{hospitalId}/new")
    public String createPatientForm(@PathVariable Long hospitalId, Model model) {
        model.addAttribute("patient", new Patient());
        model.addAttribute("hospitalId", hospitalId);
        return "newPatient";
    }

    // Сохранение нового пациента
    @PostMapping("/{hospitalId}/save")
    public String savePatient(@PathVariable Long hospitalId, @ModelAttribute("patient") Patient patient) {
        patientService.save(hospitalId, patient);
        return "redirect:/patients/" + hospitalId;
    }

    // Форма редактирования пациента
    @GetMapping("/{hospitalId}/edit/{id}")
    public String editPatientForm(@PathVariable Long hospitalId, @PathVariable Long id, Model model) {
        Patient patient = patientService.getById(id);
        model.addAttribute("patient", patient);
        model.addAttribute("hospitalId", hospitalId);
        return "editPatient";
    }

    // Обновление пациента
    @PostMapping("/{hospitalId}/update/{id}")
    public String updatePatient(@PathVariable Long hospitalId,
                                @PathVariable Long id,
                                @ModelAttribute("patient") Patient patient) {
        patientService.update(id, patient);
        return "redirect:/patients/" + hospitalId;
    }

    // Удаление пациента
    @GetMapping("/{hospitalId}/delete/{id}")
    public String deletePatient(@PathVariable Long hospitalId, @PathVariable Long id) {
        patientService.delete(id);
        return "redirect:/patients/" + hospitalId;
    }
}
