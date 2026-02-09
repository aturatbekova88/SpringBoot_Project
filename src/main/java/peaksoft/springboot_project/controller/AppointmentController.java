package peaksoft.springboot_project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot_project.entity.Appointment;
import peaksoft.springboot_project.entity.Doctor;
import peaksoft.springboot_project.entity.Patient;
import peaksoft.springboot_project.service.*;

import java.util.List;

@Controller
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final HospitalService hospitalService;
    private final DepartmentService departmentService;
    private final DoctorService doctorService;
    private final PatientService patientService;

    // Список всех записей по больнице
    @GetMapping("/{hospitalId}")
    public String getAllByHospital(@PathVariable Long hospitalId, Model model) {
        List<Appointment> appointments = appointmentService.getAllByHospital(hospitalId);
        model.addAttribute("appointments", appointments);
        model.addAttribute("hospitalId", hospitalId);
        return "listAppointment";
    }

    // Форма создания новой записи
    @GetMapping("/{hospitalId}/new")
    public String createAppointmentForm(@PathVariable Long hospitalId, Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("hospitalId", hospitalId);
        model.addAttribute("departments", departmentService.getAllByHospital(hospitalId));
        model.addAttribute("doctors", doctorService.getAllByHospital(hospitalId));
        model.addAttribute("patients", patientService.getAllByHospital(hospitalId));
        return "newAppointment";
    }

    // Сохранение новой записи
    @PostMapping("/{hospitalId}/save")
    public String saveAppointment(@PathVariable Long hospitalId,
                                  @RequestParam Long departmentId,
                                  @RequestParam Long doctorId,
                                  @RequestParam Long patientId,
                                  @RequestParam String dateTime) {
        appointmentService.save(
                hospitalId,
                departmentId,
                doctorId,
                patientId,
                java.time.LocalDateTime.parse(dateTime)
        );
        return "redirect:/appointments/" + hospitalId;
    }

    // Форма редактирования записи
    @GetMapping("/{hospitalId}/edit/{id}")
    public String editAppointmentForm(@PathVariable Long hospitalId,
                                      @PathVariable Long id,
                                      Model model) {
        Appointment appointment = appointmentService.getById(id);
        model.addAttribute("appointment", appointment);
        model.addAttribute("hospitalId", hospitalId);
        model.addAttribute("departments", departmentService.getAllByHospital(hospitalId));
        model.addAttribute("doctors", doctorService.getAllByHospital(hospitalId));
        model.addAttribute("patients", patientService.getAllByHospital(hospitalId));
        return "editAppointment";
    }

    // Обновление записи
    @PostMapping("/{hospitalId}/update/{id}")
    public String updateAppointment(@PathVariable Long hospitalId,
                                    @PathVariable Long id,
                                    @RequestParam Long departmentId,
                                    @RequestParam Long doctorId,
                                    @RequestParam Long patientId,
                                    @RequestParam String dateTime) {
        appointmentService.update(
                id,
                hospitalId,
                departmentId,
                doctorId,
                patientId,
                java.time.LocalDateTime.parse(dateTime)
        );
        return "redirect:/appointments/" + hospitalId;
    }

    // Удаление записи
    @GetMapping("/{hospitalId}/delete/{id}")
    public String deleteAppointment(@PathVariable Long hospitalId, @PathVariable Long id) {
        appointmentService.delete(id);
        return "redirect:/appointments/" + hospitalId;
    }

}
