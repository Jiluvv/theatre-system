package com.theatre.controller;

import com.theatre.model.Play;
import com.theatre.service.PlayService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/plays")
public class PlayController {
    
    @Autowired
    private PlayService playService;
    
    @GetMapping
    public String listPlays(Model model, @RequestParam(required = false) String search) {
        List<Play> plays;
        if (search != null && !search.isEmpty()) {
            plays = playService.searchPlays(search);
            model.addAttribute("search", search);
        } else {
            plays = playService.getAllPlays();
        }
        model.addAttribute("plays", plays);
        return "plays/list";
    }
    
    @GetMapping("/{id}")
    public String viewPlay(@PathVariable Long id, Model model) {
        Play play = playService.getPlayById(id)
            .orElseThrow(() -> new IllegalArgumentException("Спектакль не найден"));
        model.addAttribute("play", play);
        return "plays/view";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("play", new Play());
        return "plays/form";
    }
    
    @PostMapping
    public String createPlay(@Valid @ModelAttribute Play play, BindingResult result, 
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "plays/form";
        }
        playService.savePlay(play);
        redirectAttributes.addFlashAttribute("message", "Спектакль успешно создан");
        return "redirect:/plays";
    }
    
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Play play = playService.getPlayById(id)
            .orElseThrow(() -> new IllegalArgumentException("Спектакль не найден"));
        model.addAttribute("play", play);
        return "plays/form";
    }
    
    @PostMapping("/{id}")
    public String updatePlay(@PathVariable Long id, @Valid @ModelAttribute Play play, 
                            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "plays/form";
        }
        play.setId(id);
        playService.savePlay(play);
        redirectAttributes.addFlashAttribute("message", "Спектакль успешно обновлен");
        return "redirect:/plays";
    }
    
    @PostMapping("/{id}/delete")
    public String deletePlay(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        playService.deletePlay(id);
        redirectAttributes.addFlashAttribute("message", "Спектакль успешно удален");
        return "redirect:/plays";
    }
}




