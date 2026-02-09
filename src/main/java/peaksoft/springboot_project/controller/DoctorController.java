package peaksoft.springboot_project.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot_project.entity.Department;
import peaksoft.springboot_project.entity.Doctor;
import peaksoft.springboot_project.service.DepartmentService;
import peaksoft.springboot_project.service.DoctorService;
import peaksoft.springboot_project.service.HospitalService;


import java.util.List;

@Controller
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;
    private final DepartmentService departmentService;
    private final HospitalService hospitalService;


    // Список докторов по больнице
    @GetMapping("/hospital/{hospitalId}")
    public String listDoctors(@PathVariable Long hospitalId, Model model) {
        model.addAttribute("doctors", doctorService.getAllByHospital(hospitalId));
        model.addAttribute("hospitalId", hospitalId);
        return "listDoctor";
    }

    // Форма добавления нового доктора
    @GetMapping("/hospital/{hospitalId}/new")
    public String newDoctor(@PathVariable Long hospitalId, Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("hospitalId", hospitalId);
        model.addAttribute("departments", departmentService.getAllByHospital(hospitalId));
        return "newDoctor";
    }

    // Сохранение нового доктора
    @PostMapping("/hospital/{hospitalId}/save")
    public String saveDoctor(@PathVariable Long hospitalId,
                             @RequestParam Long departmentId,
                             @ModelAttribute Doctor doctor) {
        doctorService.save(hospitalId, departmentId, doctor);
        return "redirect:/doctors/hospital/" + hospitalId;
    }

    // Форма редактирования
    @GetMapping("/hospital/{hospitalId}/edit/{id}")
    public String editDoctor(@PathVariable Long hospitalId, @PathVariable Long id, Model model) {
        model.addAttribute("doctor", doctorService.getById(id));
        model.addAttribute("hospitalId", hospitalId);
        model.addAttribute("departments", departmentService.getAllByHospital(hospitalId));
        return "editDoctor";
    }

    // Обновление доктора
    @PostMapping("/hospital/{hospitalId}/update/{id}")
    public String updateDoctor(@PathVariable Long hospitalId,
                               @PathVariable Long id,
                               @RequestParam Long departmentId,
                               @ModelAttribute Doctor doctor) {
        doctorService.update(id, departmentId, doctor);
        return "redirect:/doctors/hospital/" + hospitalId;
    }

    // Удаление
    @GetMapping("/hospital/{hospitalId}/delete/{id}")
    public String deleteDoctor(@PathVariable Long hospitalId, @PathVariable Long id) {
        doctorService.delete(id);
        return "redirect:/doctors/hospital/" + hospitalId;
    }
}