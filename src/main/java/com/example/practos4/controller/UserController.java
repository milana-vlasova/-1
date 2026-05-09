package com.example.practos4.controller;

import com.example.practos4.model.User;
import com.example.practos4.service.UserService;
import com.example.practos4.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<User> users = userService.findAll(page, pageSize);
        int totalPages = userService.getTotalPages(pageSize);
        model.addAttribute("users", users);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "users";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("roles", roleService.findAll());
        return "users-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String email,
                         @RequestParam String phone,
                         @RequestParam Long roleId,
                         RedirectAttributes redirectAttributes) {
        if (username == null || username.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Имя пользователя не может быть пустым");
            return "redirect:/users/create";
        }
        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        user.setRoleId(roleId);
        user.setRegistrationDate(LocalDate.now());
        userService.save(user);
        redirectAttributes.addFlashAttribute("success", "Пользователь успешно добавлен");
        return "redirect:/users";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        User user = userService.findById(id).orElse(null);
        if (user == null) {
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        model.addAttribute("roles", roleService.findAll());
        return "users-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String username,
                       @RequestParam String password,
                       @RequestParam String email,
                       @RequestParam String phone,
                       @RequestParam Long roleId,
                       RedirectAttributes redirectAttributes) {
        User user = userService.findById(id).orElse(null);
        if (user == null) {
            return "redirect:/users";
        }
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        user.setRoleId(roleId);
        userService.save(user);
        redirectAttributes.addFlashAttribute("success", "Пользователь успешно обновлён");
        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        userService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Пользователь успешно удалён");
        return "redirect:/users";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        User user = userService.findById(id).orElse(null);
        if (user == null) {
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        return "users-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam String username, Model model) {
        List<User> users = userService.findByUsername(username).map(List::of).orElse(List.of());
        model.addAttribute("users", users);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "users";
    }
}