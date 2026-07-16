package com.taskflow.todo.controller;


import com.taskflow.todo.entity.Status;
import com.taskflow.todo.entity.Task;
import com.taskflow.todo.entity.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;
    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public String viewTasks(Model model){
        model.addAttribute("tasks",service.getAllTasks());
        return "tasks";
    }

    @GetMapping("/new")
    public String showAddtasForm(Model model){
        model.addAttribute("task",new Task());
        return "add-task";
    }

    @PostMapping("/save")
    public String saveTask(@Valid @ModelAttribute("task") Task task, BindingResult result){
        if(result.hasErrors()) return "add-task";
        service.saveTask(task);
        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        model.addAttribute("task", service.getTaskById(id));

        return "edit-task";
    }

    @PostMapping("/update")
    public String updateTask(@Valid @ModelAttribute("task") Task task,
                             BindingResult result) {

        if(result.hasErrors()){
            return "edit-task";
        }

        service.updateTask(task);

        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){

        service.deleteTask(id);

        return "redirect:/tasks";
    }

    @GetMapping("/complete/{id}")
    public String completeTask(@PathVariable Long id){

        Task task = service.getTaskById(id);

        task.setStatus(Status.COMPLETED);

        service.updateTask(task);

        return "redirect:/tasks";
    }

    @GetMapping("/search")
    public String searchTasks(@RequestParam("keyword") String keyword,
                              Model model) {

        model.addAttribute("tasks", service.searchTasks(keyword));
        model.addAttribute("keyword", keyword);

        return "tasks";
    }

    @GetMapping("/status/{status}")
    public String filterByStatus(@PathVariable Status status,
                                 Model model) {

        model.addAttribute("tasks", service.getTasksByStatus(status));

        return "tasks";
    }

}
