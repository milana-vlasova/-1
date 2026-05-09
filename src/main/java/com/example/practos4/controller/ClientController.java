package com.example.practos4.controller;

import com.example.practos4.model.Client;
import com.example.practos4.service.ClientService;
import com.example.practos4.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<Client> clients = clientService.findAll(page, pageSize);
        int totalPages = clientService.getTotalPages(pageSize);
        model.addAttribute("clients", clients);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "clients";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("users", userService.findAll());
        return "clients-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam String firstName,
                         @RequestParam String lastName,
                         @RequestParam(required = false) LocalDate birthday,
                         @RequestParam(required = false) String allergies,
                         @RequestParam Long userId,
                         RedirectAttributes redirectAttributes) {
        if (firstName == null || firstName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Имя не может быть пустым");
            return "redirect:/clients/create";
        }
        Client client = new Client();
        client.setFirstName(firstName.trim());
        client.setLastName(lastName.trim());
        client.setBirthday(birthday);
        client.setAllergies(allergies);
        client.setUserId(userId);
        clientService.save(client);
        redirectAttributes.addFlashAttribute("success", "Клиент успешно добавлен");
        return "redirect:/clients";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Client client = clientService.findById(id).orElse(null);
        if (client == null) {
            return "redirect:/clients";
        }
        model.addAttribute("client", client);
        model.addAttribute("users", userService.findAll());
        return "clients-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String firstName,
                       @RequestParam String lastName,
                       @RequestParam(required = false) LocalDate birthday,
                       @RequestParam(required = false) String allergies,
                       @RequestParam Long userId,
                       RedirectAttributes redirectAttributes) {
        Client client = clientService.findById(id).orElse(null);
        if (client == null) {
            return "redirect:/clients";
        }
        client.setFirstName(firstName);
        client.setLastName(lastName);
        client.setBirthday(birthday);
        client.setAllergies(allergies);
        client.setUserId(userId);
        clientService.save(client);
        redirectAttributes.addFlashAttribute("success", "Клиент успешно обновлён");
        return "redirect:/clients";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        clientService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Клиент успешно удалён");
        return "redirect:/clients";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Client client = clientService.findById(id).orElse(null);
        if (client == null) {
            return "redirect:/clients";
        }
        model.addAttribute("client", client);
        return "clients-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam String lastName, Model model) {
        List<Client> clients = clientService.findByLastName(lastName);
        model.addAttribute("clients", clients);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "clients";
    }
}