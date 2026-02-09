package peaksoft.springboot_project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot_project.entity.Department;
import peaksoft.springboot_project.service.DepartmentService;

import java.util.List;

@Controller
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    // Список всех департаментов по хоспиталу
    @GetMapping("/{hospitalId}")
    public String getAllDepartments(@PathVariable Long hospitalId, Model model) {
        List<Department> departments = departmentService.getAllByHospital(hospitalId);
        model.addAttribute("departments", departments);
        model.addAttribute("hospitalId", hospitalId);
        return "listDepartment";
    }

    // Форма добавления нового департамента
    @GetMapping("/{hospitalId}/new")
    public String createDepartmentForm(@PathVariable Long hospitalId, Model model) {
        model.addAttribute("department", new Department());
        model.addAttribute("hospitalId", hospitalId);
        return "newDepartment";
    }

    // Сохранение нового департамента
    @PostMapping("/{hospitalId}/save")
    public String saveDepartment(@PathVariable Long hospitalId,
                                 @ModelAttribute("department") Department department) {
        departmentService.save(hospitalId, department);
        return "redirect:/departments/" + hospitalId;
    }

    // Форма редактирования департамента
    @GetMapping("/{hospitalId}/edit/{id}")
    public String editDepartmentForm(@PathVariable Long hospitalId,
                                     @PathVariable Long id, Model model) {
        Department department = departmentService.getById(id);
        model.addAttribute("department", department);
        model.addAttribute("hospitalId", hospitalId);
        return "editDepartment";
    }

    // Обновление департамента
    @PostMapping("/{hospitalId}/update/{id}")
    public String updateDepartment(@PathVariable Long hospitalId,
                                   @PathVariable Long id,
                                   @ModelAttribute("department") Department department) {
        departmentService.update(id, department);
        return "redirect:/departments/" + hospitalId;
    }

    // Удаление департамента
    @GetMapping("/{hospitalId}/delete/{id}")
    public String deleteDepartment(@PathVariable Long hospitalId,
                                   @PathVariable Long id) {
        departmentService.delete(id);
        return "redirect:/departments/" + hospitalId;
    }

}
