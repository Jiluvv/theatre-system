package com.theatre.controller;

import com.theatre.service.PlayService;
import com.theatre.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private PlayService playService;
    
    @Autowired
    private ScheduleService scheduleService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("plays", playService.getAllPlays());
        model.addAttribute("upcomingShows", scheduleService.getUpcomingShows());
        return "index";
    }
    
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}


