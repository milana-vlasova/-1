package com.example.practos4.controller;

import com.example.practos4.model.Certificate;
import com.example.practos4.service.CertificateService;
import com.example.practos4.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/certificates")
public class CertificateController {

    @Autowired
    private CertificateService certificateService;

    @Autowired
    private ClientService clientService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<Certificate> certificates = certificateService.findAll(page, pageSize);
        int totalPages = certificateService.getTotalPages(pageSize);
        model.addAttribute("certificates", certificates);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "certificates";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("clients", clientService.findAll());
        return "certificates-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam Boolean availability,
                         @RequestParam(required = false) Long clientId,
                         RedirectAttributes redirectAttributes) {
        Certificate certificate = new Certificate();
        certificate.setAvailability(availability);
        certificate.setClientId(clientId);
        certificateService.save(certificate);
        redirectAttributes.addFlashAttribute("success", "Сертификат успешно добавлен");
        return "redirect:/certificates";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Certificate certificate = certificateService.findById(id).orElse(null);
        if (certificate == null) {
            return "redirect:/certificates";
        }
        model.addAttribute("certificate", certificate);
        model.addAttribute("clients", clientService.findAll());
        return "certificates-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam Boolean availability,
                       @RequestParam(required = false) Long clientId,
                       RedirectAttributes redirectAttributes) {
        Certificate certificate = certificateService.findById(id).orElse(null);
        if (certificate == null) {
            return "redirect:/certificates";
        }
        certificate.setAvailability(availability);
        certificate.setClientId(clientId);
        certificateService.save(certificate);
        redirectAttributes.addFlashAttribute("success", "Сертификат успешно обновлён");
        return "redirect:/certificates";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        certificateService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Сертификат успешно удалён");
        return "redirect:/certificates";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Certificate certificate = certificateService.findById(id).orElse(null);
        if (certificate == null) {
            return "redirect:/certificates";
        }
        model.addAttribute("certificate", certificate);
        return "certificates-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam Long clientId, Model model) {
        List<Certificate> certificates = certificateService.findByClientId(clientId);
        model.addAttribute("certificates", certificates);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "certificates";
    }
}