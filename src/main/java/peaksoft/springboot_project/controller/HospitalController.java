package peaksoft.springboot_project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot_project.entity.Hospital;
import peaksoft.springboot_project.service.HospitalService;

import java.util.List;

@Controller
@RequestMapping("/hospitals")
@RequiredArgsConstructor
public class HospitalController {

    private final HospitalService hospitalService;

    // Список всех больниц
    @GetMapping
    public String getAllHospitals(Model model) {
        List<Hospital> hospitals = hospitalService.getAll();
        model.addAttribute("hospitals", hospitals);
        return "listHospital";
    }

    // Форма создания новой больницы
    @GetMapping("/new")
    public String createHospitalForm(Model model) {
        model.addAttribute("hospital", new Hospital());
        return "newHospital";
    }

    // Сохранение новой больницы
    @PostMapping("/save")
    public String saveHospital(@ModelAttribute("hospital") Hospital hospital) {
        hospitalService.save(hospital);
        return "redirect:/hospitals";
    }

    @GetMapping("/view/{id}")
    public String viewHospital(@PathVariable Long id, Model model) {
        Hospital hospital = hospitalService.getById(id);
        model.addAttribute("hospital", hospital);
        return "viewHospital";
    }

    // Форма редактирования больницы
    @GetMapping("/edit/{id}")
    public String editHospitalForm(@PathVariable Long id, Model model) {
        Hospital hospital = hospitalService.getById(id);
        model.addAttribute("hospital", hospital);
        return "editHospital";
    }

    // Обновление больницы
    @PostMapping("/update/{id}")
    public String updateHospital(@PathVariable Long id,
                                 @ModelAttribute("hospital") Hospital hospital) {
        hospitalService.update(id, hospital);
        return "redirect:/hospitals";
    }

    // Удаление больницы
    @GetMapping("/delete/{id}")
    public String deleteHospital(@PathVariable Long id) {
        hospitalService.delete(id);
        return "redirect:/hospitals";
    }
}
