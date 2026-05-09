package com.example.practos4.controller;

import com.example.practos4.model.SalonService;
import com.example.practos4.service.SalonServiceStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/services")
public class ServiceController {

    @Autowired
    private SalonServiceStorage salonServiceStorage;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<SalonService> services = salonServiceStorage.findAll(page, pageSize);
        int totalPages = salonServiceStorage.getTotalPages(pageSize);
        model.addAttribute("services", services);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "services";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        return "services-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam String serviceName,
                         @RequestParam Integer durationMinutes,
                         @RequestParam BigDecimal price,
                         @RequestParam(required = false) String description,
                         RedirectAttributes redirectAttributes) {
        if (serviceName == null || serviceName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Название услуги не может быть пустым");
            return "redirect:/services/create";
        }
        SalonService service = new SalonService();
        service.setServiceName(serviceName.trim());
        service.setDurationMinutes(durationMinutes);
        service.setPrice(price);
        service.setDescription(description);
        salonServiceStorage.save(service);
        redirectAttributes.addFlashAttribute("success", "Услуга успешно добавлена");
        return "redirect:/services";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        SalonService service = salonServiceStorage.findById(id).orElse(null);
        if (service == null) {
            return "redirect:/services";
        }
        model.addAttribute("service", service);
        return "services-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String serviceName,
                       @RequestParam Integer durationMinutes,
                       @RequestParam BigDecimal price,
                       @RequestParam(required = false) String description,
                       RedirectAttributes redirectAttributes) {
        SalonService service = salonServiceStorage.findById(id).orElse(null);
        if (service == null) {
            return "redirect:/services";
        }
        service.setServiceName(serviceName);
        service.setDurationMinutes(durationMinutes);
        service.setPrice(price);
        service.setDescription(description);
        salonServiceStorage.save(service);
        redirectAttributes.addFlashAttribute("success", "Услуга успешно обновлена");
        return "redirect:/services";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        salonServiceStorage.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Услуга успешно удалена");
        return "redirect:/services";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        SalonService service = salonServiceStorage.findById(id).orElse(null);
        if (service == null) {
            return "redirect:/services";
        }
        model.addAttribute("service", service);
        return "services-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam String name, Model model) {
        List<SalonService> services = salonServiceStorage.findByServiceName(name);
        model.addAttribute("services", services);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "services";
    }
}