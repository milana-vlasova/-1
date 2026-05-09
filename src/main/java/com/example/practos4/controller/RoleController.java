package com.example.practos4.controller;

import com.example.practos4.model.Role;
import com.example.practos4.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<Role> roles = roleService.findAll(page, pageSize);
        int totalPages = roleService.getTotalPages(pageSize);
        model.addAttribute("roles", roles);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "roles";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("role", new Role());
        return "roles-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam String roleName, RedirectAttributes redirectAttributes) {
        if (roleName == null || roleName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Название роли не может быть пустым");
            return "redirect:/roles/create";
        }
        Role role = new Role();
        role.setRoleName(roleName.trim());
        roleService.save(role);
        redirectAttributes.addFlashAttribute("success", "Роль успешно добавлена");
        return "redirect:/roles";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Role role = roleService.findById(id).orElse(null);
        if (role == null) {
            return "redirect:/roles";
        }
        model.addAttribute("role", role);
        return "roles-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @RequestParam String roleName, RedirectAttributes redirectAttributes) {
        if (roleName == null || roleName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Название роли не может быть пустым");
            return "redirect:/roles/edit/" + id;
        }
        Role role = roleService.findById(id).orElse(null);
        if (role != null) {
            role.setRoleName(roleName.trim());
            roleService.save(role);
            redirectAttributes.addFlashAttribute("success", "Роль успешно обновлена");
        }
        return "redirect:/roles";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        roleService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Роль успешно удалена");
        return "redirect:/roles";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Role role = roleService.findById(id).orElse(null);
        if (role == null) {
            return "redirect:/roles";
        }
        model.addAttribute("role", role);
        return "roles-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam String name, Model model) {
        List<Role> roles = roleService.findByRoleName(name).map(List::of).orElse(List.of());
        model.addAttribute("roles", roles);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "roles";
    }
}