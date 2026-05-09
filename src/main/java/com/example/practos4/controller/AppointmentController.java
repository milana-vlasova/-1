package com.example.practos4.controller;

import com.example.practos4.model.Appointment;
import com.example.practos4.service.AppointmentService;
import com.example.practos4.service.ClientService;
import com.example.practos4.service.EmployeeService;
import com.example.practos4.service.SalonServiceStorage;
import com.example.practos4.service.InfoAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private SalonServiceStorage salonServiceStorage;

    @Autowired
    private InfoAppointmentService infoAppointmentService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        int pageSize = 5;
        List<Appointment> appointments = appointmentService.findAll(page, pageSize);
        int totalPages = appointmentService.getTotalPages(pageSize);
        model.addAttribute("appointments", appointments);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "appointments";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        model.addAttribute("services", salonServiceStorage.findAll());
        model.addAttribute("infoAppointments", infoAppointmentService.findAll());
        return "appointments-create";
    }

    @PostMapping("/create")
    public String create(@RequestParam Long clientId,
                         @RequestParam Long employeeId,
                         @RequestParam Long servicesId,
                         @RequestParam Long informationAboutAppointmentId,
                         RedirectAttributes redirectAttributes) {
        Appointment appointment = new Appointment();
        appointment.setClientId(clientId);
        appointment.setEmployeeId(employeeId);
        appointment.setServicesId(servicesId);
        appointment.setInformationAboutAppointmentId(informationAboutAppointmentId);
        appointmentService.save(appointment);
        redirectAttributes.addFlashAttribute("success", "Запись успешно добавлена");
        return "redirect:/appointments";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Appointment appointment = appointmentService.findById(id).orElse(null);
        if (appointment == null) {
            return "redirect:/appointments";
        }
        model.addAttribute("appointment", appointment);
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        model.addAttribute("services", salonServiceStorage.findAll());
        model.addAttribute("infoAppointments", infoAppointmentService.findAll());
        return "appointments-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam Long clientId,
                       @RequestParam Long employeeId,
                       @RequestParam Long servicesId,
                       @RequestParam Long informationAboutAppointmentId,
                       RedirectAttributes redirectAttributes) {
        Appointment appointment = appointmentService.findById(id).orElse(null);
        if (appointment == null) {
            return "redirect:/appointments";
        }
        appointment.setClientId(clientId);
        appointment.setEmployeeId(employeeId);
        appointment.setServicesId(servicesId);
        appointment.setInformationAboutAppointmentId(informationAboutAppointmentId);
        appointmentService.save(appointment);
        redirectAttributes.addFlashAttribute("success", "Запись успешно обновлена");
        return "redirect:/appointments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        appointmentService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Запись успешно удалена");
        return "redirect:/appointments";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Appointment appointment = appointmentService.findById(id).orElse(null);
        if (appointment == null) {
            return "redirect:/appointments";
        }
        model.addAttribute("appointment", appointment);
        return "appointments-view";
    }

    @GetMapping("/search")
    public String search(@RequestParam Long clientId, Model model) {
        List<Appointment> appointments = appointmentService.findByClientId(clientId);
        model.addAttribute("appointments", appointments);
        model.addAttribute("currentPage", 0);
        model.addAttribute("totalPages", 1);
        return "appointments";
    }
}