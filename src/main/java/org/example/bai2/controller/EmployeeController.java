package org.example.bai2.controller;

import jakarta.validation.Valid;
import org.example.bai2.model.EmployeeDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/hr")
public class EmployeeController {
    @GetMapping("/add-employee")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDTO());
        return "add-employee";
    }

    // Xảy ra lôi vì đặt sai thứ tự Binding Result phải ở ngay sau object có @Valid
    @PostMapping("/add-employee")
    public String addEmployee(@Valid @ModelAttribute("employee") EmployeeDTO employeeDTO,
                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-employee";
        }
        return "redirect:/hr/add-employee";
    }
}
