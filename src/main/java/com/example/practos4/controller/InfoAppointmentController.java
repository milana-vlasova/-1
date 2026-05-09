package com.example.practos4.controller;

import com.example.practos4.model.InfoAppointment;
import com.example.practos4.service.InfoAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/info-appointments")
public class InfoAppointmentController {

    @Autowired
    private InfoAppointmentService infoAppointmentService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<InfoAppointment> infoAppointments = infoAppointmentService.findAll(page, pageSize);
        int totalPages = infoAppointmentService.getTotalPages(pageSize);
        model.addAttribute("infoAppointments", infoAppointments);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "info-appointments";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        return "info-appointments-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam String appointmentDate,
                         @RequestParam String status,
                         @RequestParam BigDecimal totalPrice,
                         RedirectAttributes redirectAttributes) {
        if (appointmentDate == null || appointmentDate.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Дата и время не могут быть пустыми");
            return "redirect:/info-appointments/create";
        }
        InfoAppointment infoAppointment = new InfoAppointment();
        infoAppointment.setAppointmentDate(appointmentDate);
        infoAppointment.setStatus(status);
        infoAppointment.setTotalPrice(totalPrice);
        infoAppointmentService.save(infoAppointment);
        redirectAttributes.addFlashAttribute("success", "Информация о записи успешно добавлена");
        return "redirect:/info-appointments";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        InfoAppointment infoAppointment = infoAppointmentService.findById(id).orElse(null);
        if (infoAppointment == null) {
            return "redirect:/info-appointments";
        }
        model.addAttribute("infoAppointment", infoAppointment);
        return "info-appointments-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String appointmentDate,
                       @RequestParam String status,
                       @RequestParam BigDecimal totalPrice,
                       RedirectAttributes redirectAttributes) {
        InfoAppointment infoAppointment = infoAppointmentService.findById(id).orElse(null);
        if (infoAppointment == null) {
            return "redirect:/info-appointments";
        }
        infoAppointment.setAppointmentDate(appointmentDate);
        infoAppointment.setStatus(status);
        infoAppointment.setTotalPrice(totalPrice);
        infoAppointmentService.save(infoAppointment);
        redirectAttributes.addFlashAttribute("success", "Информация о записи успешно обновлена");
        return "redirect:/info-appointments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        infoAppointmentService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Информация о записи успешно удалена");
        return "redirect:/info-appointments";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        InfoAppointment infoAppointment = infoAppointmentService.findById(id).orElse(null);
        if (infoAppointment == null) {
            return "redirect:/info-appointments";
        }
        model.addAttribute("infoAppointment", infoAppointment);
        return "info-appointments-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam String status, Model model) {
        List<InfoAppointment> infoAppointments = infoAppointmentService.findByStatus(status);
        model.addAttribute("infoAppointments", infoAppointments);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "info-appointments";
    }
}