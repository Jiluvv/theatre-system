package com.theatre.controller;

import com.theatre.model.Ticket;
import com.theatre.model.User;
import com.theatre.service.ScheduleService;
import com.theatre.service.TicketService;
import com.theatre.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tickets")
public class TicketController {
    
    @Autowired
    private TicketService ticketService;
    
    @Autowired
    private ScheduleService scheduleService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String listTickets(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(auth.getName()).orElse(null);
        
        if (currentUser != null && currentUser.hasRole("ADMIN")) {
            model.addAttribute("tickets", ticketService.getAllTickets());
        } else if (currentUser != null) {
            model.addAttribute("tickets", ticketService.getTicketsByUser(currentUser.getId()));
        } else {
            model.addAttribute("tickets", java.util.Collections.emptyList());
        }
        return "tickets/list";
    }
    
    @GetMapping("/schedule/{scheduleId}")
    public String showTicketForm(@PathVariable Long scheduleId, Model model) {
        var schedule = scheduleService.getScheduleById(scheduleId)
            .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));
        
        model.addAttribute("schedule", schedule);
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("availableSeats", ticketService.getAvailableSeats(scheduleId));
        model.addAttribute("occupiedSeats", ticketService.getOccupiedSeats(scheduleId));
        model.addAttribute("totalSeats", schedule.getHall().getTotalSeats());
        model.addAttribute("rows", calculateRows(schedule.getHall().getTotalSeats()));
        model.addAttribute("seatsPerRow", calculateSeatsPerRow(schedule.getHall().getTotalSeats()));
        return "tickets/form";
    }
    
    private int calculateRows(int totalSeats) {
        // Примерная схема: 10 мест в ряду
        return (int) Math.ceil(totalSeats / 10.0);
    }
    
    private int calculateSeatsPerRow(int totalSeats) {
        return 10;
    }
    
    @PostMapping("/schedule/{scheduleId}")
    public String createTicket(@PathVariable Long scheduleId, @RequestParam Integer seatNumber,
                              Model model, RedirectAttributes redirectAttributes) {
        var schedule = scheduleService.getScheduleById(scheduleId)
            .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
        
        Ticket ticket = new Ticket();
        ticket.setSchedule(schedule);
        ticket.setUser(currentUser);
        ticket.setSeatNumber(seatNumber);
        
        try {
            ticketService.saveTicket(ticket);
            redirectAttributes.addFlashAttribute("message", "Билет успешно забронирован");
            return "redirect:/tickets";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("schedule", schedule);
            model.addAttribute("availableSeats", ticketService.getAvailableSeats(scheduleId));
            model.addAttribute("occupiedSeats", ticketService.getOccupiedSeats(scheduleId));
            model.addAttribute("totalSeats", schedule.getHall().getTotalSeats());
            model.addAttribute("rows", calculateRows(schedule.getHall().getTotalSeats()));
            model.addAttribute("seatsPerRow", calculateSeatsPerRow(schedule.getHall().getTotalSeats()));
            return "tickets/form";
        }
    }
    
    @GetMapping("/{id}")
    public String viewTicket(@PathVariable Long id, Model model) {
        Ticket ticket = ticketService.getTicketById(id)
            .orElseThrow(() -> new IllegalArgumentException("Билет не найден"));
        model.addAttribute("ticket", ticket);
        return "tickets/view";
    }
    
    @PostMapping("/{id}/cancel")
    public String cancelTicket(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        ticketService.updateTicketStatus(id, Ticket.TicketStatus.CANCELLED);
        redirectAttributes.addFlashAttribute("message", "Билет отменен");
        return "redirect:/tickets";
    }
    
    @PostMapping("/{id}/delete")
    public String deleteTicket(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        ticketService.deleteTicket(id);
        redirectAttributes.addFlashAttribute("message", "Билет удален");
        return "redirect:/tickets";
    }
    
    @GetMapping("/search")
    public String searchTickets(@RequestParam String phone, Model model) {
        model.addAttribute("tickets", ticketService.getTicketsByPhone(phone));
        model.addAttribute("phone", phone);
        return "tickets/list";
    }
}

