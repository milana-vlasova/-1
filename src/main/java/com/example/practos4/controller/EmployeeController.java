package com.example.practos4.controller;

import com.example.practos4.model.Employee;
import com.example.practos4.service.EmployeeService;
import com.example.practos4.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<Employee> employees = employeeService.findAll(page, pageSize);
        int totalPages = employeeService.getTotalPages(pageSize);
        model.addAttribute("employees", employees);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "employees";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("users", userService.findAll());
        return "employees-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam String position,
                         @RequestParam LocalDate hireDate,
                         @RequestParam BigDecimal salary,
                         @RequestParam Long userId,
                         RedirectAttributes redirectAttributes) {
        if (position == null || position.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Должность не может быть пустой");
            return "redirect:/employees/create";
        }
        Employee employee = new Employee();
        employee.setPosition(position.trim());
        employee.setHireDate(hireDate);
        employee.setSalary(salary);
        employee.setUserId(userId);
        employeeService.save(employee);
        redirectAttributes.addFlashAttribute("success", "Сотрудник успешно добавлен");
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Employee employee = employeeService.findById(id).orElse(null);
        if (employee == null) {
            return "redirect:/employees";
        }
        model.addAttribute("employee", employee);
        model.addAttribute("users", userService.findAll());
        return "employees-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String position,
                       @RequestParam LocalDate hireDate,
                       @RequestParam BigDecimal salary,
                       @RequestParam Long userId,
                       RedirectAttributes redirectAttributes) {
        Employee employee = employeeService.findById(id).orElse(null);
        if (employee == null) {
            return "redirect:/employees";
        }
        employee.setPosition(position);
        employee.setHireDate(hireDate);
        employee.setSalary(salary);
        employee.setUserId(userId);
        employeeService.save(employee);
        redirectAttributes.addFlashAttribute("success", "Сотрудник успешно обновлён");
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        employeeService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Сотрудник успешно удалён");
        return "redirect:/employees";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Employee employee = employeeService.findById(id).orElse(null);
        if (employee == null) {
            return "redirect:/employees";
        }
        model.addAttribute("employee", employee);
        return "employees-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam String position, Model model) {
        List<Employee> employees = employeeService.findByPosition(position);
        model.addAttribute("employees", employees);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "employees";
    }
}