package com.demo.tasks.controller;

import com.demo.tasks.model.Task;
import com.demo.tasks.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tasks", taskService.findAll());
        model.addAttribute("totalCompleted", taskService.countCompleted());
        model.addAttribute("totalPending", taskService.countPending());
        model.addAttribute("newTask", new Task());
        return "tasks/list";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("newTask") Task task,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("tasks", taskService.findAll());
            model.addAttribute("totalCompleted", taskService.countCompleted());
            model.addAttribute("totalPending", taskService.countPending());
            model.addAttribute("showModal", true);
            return "tasks/list";
        }
        taskService.save(task);
        redirectAttrs.addFlashAttribute("successMsg", "¡Tarea creada correctamente!");
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Task task = taskService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada: " + id));
        model.addAttribute("task", task);
        return "tasks/edit";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id,
                       @Valid @ModelAttribute("task") Task task,
                       BindingResult result,
                       RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            return "tasks/edit";
        }
        task.setId(id);
        // Preserve completed status
        taskService.findById(id).ifPresent(existing -> task.setCompleted(existing.isCompleted()));
        taskService.save(task);
        redirectAttrs.addFlashAttribute("successMsg", "Tarea actualizada correctamente.");
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        taskService.toggleCompleted(id);
        redirectAttrs.addFlashAttribute("successMsg", "Estado de la tarea actualizado.");
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        taskService.deleteById(id);
        redirectAttrs.addFlashAttribute("successMsg", "Tarea eliminada.");
        return "redirect:/tasks";
    }
}
