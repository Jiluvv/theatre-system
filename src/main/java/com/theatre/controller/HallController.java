package com.theatre.controller;

import com.theatre.model.Hall;
import com.theatre.service.HallService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/halls")
public class HallController {
    
    @Autowired
    private HallService hallService;
    
    @GetMapping
    public String listHalls(Model model) {
        model.addAttribute("halls", hallService.getAllHalls());
        return "halls/list";
    }
    
    @GetMapping("/{id}")
    public String viewHall(@PathVariable Long id, Model model) {
        Hall hall = hallService.getHallById(id)
            .orElseThrow(() -> new IllegalArgumentException("Зал не найден"));
        model.addAttribute("hall", hall);
        return "halls/view";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("hall", new Hall());
        return "halls/form";
    }
    
    @PostMapping
    public String createHall(@Valid @ModelAttribute Hall hall, BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "halls/form";
        }
        hallService.saveHall(hall);
        redirectAttributes.addFlashAttribute("message", "Зал успешно создан");
        return "redirect:/halls";
    }
    
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Hall hall = hallService.getHallById(id)
            .orElseThrow(() -> new IllegalArgumentException("Зал не найден"));
        model.addAttribute("hall", hall);
        return "halls/form";
    }
    
    @PostMapping("/{id}")
    public String updateHall(@PathVariable Long id, @Valid @ModelAttribute Hall hall,
                            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "halls/form";
        }
        hall.setId(id);
        hallService.saveHall(hall);
        redirectAttributes.addFlashAttribute("message", "Зал успешно обновлен");
        return "redirect:/halls";
    }
    
    @PostMapping("/{id}/delete")
    public String deleteHall(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        hallService.deleteHall(id);
        redirectAttributes.addFlashAttribute("message", "Зал успешно удален");
        return "redirect:/halls";
    }
}

