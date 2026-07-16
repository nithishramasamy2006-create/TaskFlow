package com.taskflow.todo.controller;

import com.taskflow.todo.entity.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final TaskService service;

    public HomeController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("totalTasks", service.getAllTasks().size());
        model.addAttribute("completed", service.getCompletedCount());
        model.addAttribute("pending", service.getPendingCount());
        model.addAttribute("high", service.getHighPriorityCount());
        return "dashboard";
    }
}