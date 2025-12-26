package com.theatre.controller;

import com.theatre.model.Actor;
import com.theatre.service.ActorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/actors")
public class ActorController {
    
    @Autowired
    private ActorService actorService;
    
    @GetMapping
    public String listActors(Model model, @RequestParam(required = false) String search) {
        List<Actor> actors;
        if (search != null && !search.isEmpty()) {
            actors = actorService.searchActors(search);
            model.addAttribute("search", search);
        } else {
            actors = actorService.getAllActors();
        }
        model.addAttribute("actors", actors);
        return "actors/list";
    }
    
    @GetMapping("/{id}")
    public String viewActor(@PathVariable Long id, Model model) {
        Actor actor = actorService.getActorById(id)
            .orElseThrow(() -> new IllegalArgumentException("Актер не найден"));
        model.addAttribute("actor", actor);
        return "actors/view";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("actor", new Actor());
        return "actors/form";
    }
    
    @PostMapping
    public String createActor(@Valid @ModelAttribute Actor actor, BindingResult result,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "actors/form";
        }
        actorService.saveActor(actor);
        redirectAttributes.addFlashAttribute("message", "Актер успешно создан");
        return "redirect:/actors";
    }
    
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Actor actor = actorService.getActorById(id)
            .orElseThrow(() -> new IllegalArgumentException("Актер не найден"));
        model.addAttribute("actor", actor);
        return "actors/form";
    }
    
    @PostMapping("/{id}")
    public String updateActor(@PathVariable Long id, @Valid @ModelAttribute Actor actor,
                            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "actors/form";
        }
        actor.setId(id);
        actorService.saveActor(actor);
        redirectAttributes.addFlashAttribute("message", "Актер успешно обновлен");
        return "redirect:/actors";
    }
    
    @PostMapping("/{id}/delete")
    public String deleteActor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        actorService.deleteActor(id);
        redirectAttributes.addFlashAttribute("message", "Актер успешно удален");
        return "redirect:/actors";
    }
}




