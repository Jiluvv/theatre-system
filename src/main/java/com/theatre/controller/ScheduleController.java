package com.theatre.controller;

import com.theatre.model.Schedule;
import com.theatre.service.HallService;
import com.theatre.service.PlayService;
import com.theatre.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/schedules")
public class ScheduleController {
    
    @Autowired
    private ScheduleService scheduleService;
    
    @Autowired
    private PlayService playService;
    
    @Autowired
    private HallService hallService;
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String listSchedules(Model model) {
        model.addAttribute("schedules", scheduleService.getAllSchedules());
        return "schedules/list";
    }
    
    @GetMapping("/upcoming")
    public String upcomingShows(Model model) {
        model.addAttribute("schedules", scheduleService.getUpcomingShows());
        return "schedules/list";
    }
    
    @GetMapping("/{id}")
    public String viewSchedule(@PathVariable Long id, Model model) {
        Schedule schedule = scheduleService.getScheduleById(id)
            .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));
        model.addAttribute("schedule", schedule);
        return "schedules/view";
    }
    
    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String showCreateForm(Model model) {
        model.addAttribute("schedule", new Schedule());
        model.addAttribute("plays", playService.getAllPlays());
        model.addAttribute("halls", hallService.getAllHalls());
        return "schedules/form";
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String createSchedule(@RequestParam Long playId, @RequestParam Long hallId,
                                @Valid @ModelAttribute Schedule schedule, BindingResult result,
                                RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("plays", playService.getAllPlays());
            model.addAttribute("halls", hallService.getAllHalls());
            return "schedules/form";
        }
        
        schedule.setPlay(playService.getPlayById(playId)
            .orElseThrow(() -> new IllegalArgumentException("Спектакль не найден")));
        schedule.setHall(hallService.getHallById(hallId)
            .orElseThrow(() -> new IllegalArgumentException("Зал не найден")));
        
        scheduleService.saveSchedule(schedule);
        redirectAttributes.addFlashAttribute("message", "Расписание успешно создано");
        return "redirect:/schedules";
    }
    
    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        Schedule schedule = scheduleService.getScheduleById(id)
            .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));
        model.addAttribute("schedule", schedule);
        model.addAttribute("plays", playService.getAllPlays());
        model.addAttribute("halls", hallService.getAllHalls());
        return "schedules/form";
    }
    
    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateSchedule(@PathVariable Long id, @RequestParam Long playId, @RequestParam Long hallId,
                                @Valid @ModelAttribute Schedule schedule, BindingResult result,
                                RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("plays", playService.getAllPlays());
            model.addAttribute("halls", hallService.getAllHalls());
            return "schedules/form";
        }
        
        schedule.setId(id);
        schedule.setPlay(playService.getPlayById(playId)
            .orElseThrow(() -> new IllegalArgumentException("Спектакль не найден")));
        schedule.setHall(hallService.getHallById(hallId)
            .orElseThrow(() -> new IllegalArgumentException("Зал не найден")));
        
        scheduleService.saveSchedule(schedule);
        redirectAttributes.addFlashAttribute("message", "Расписание успешно обновлено");
        return "redirect:/schedules";
    }
    
    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteSchedule(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        scheduleService.deleteSchedule(id);
        redirectAttributes.addFlashAttribute("message", "Расписание успешно удалено");
        return "redirect:/schedules";
    }
}

