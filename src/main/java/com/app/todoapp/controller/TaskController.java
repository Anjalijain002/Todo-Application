package com.app.todoapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.todoapp.models.Task;
import com.app.todoapp.service.TaskService;


@Controller
//@RequestMapping("/tasks")
public class TaskController {

	
	@Autowired
	private TaskService taskService;
	
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	
	
	//get all list
	@GetMapping
	public String getTasks(Model model ) {
		List<Task> tasks = taskService.getAllTasks();
		model.addAttribute("tasks", tasks);
		return "tasks";
	}
	
	
	//insert todo task
	@PostMapping
	public String createTasks(@RequestParam String  title) {
		taskService.createTask(title);
		return "redirect:/";
	}
	
	@GetMapping("/{id}/delete")
	public String deleteTasks(@PathVariable Long id) {
		taskService.deleteTask(id);
		
		return "redirect:/";
	}
	
	@GetMapping("/{id}/toggle")
	public String toggleTasks(@PathVariable Long id) {
		taskService.toggleTask(id);
		
		return "redirect:/";
	}
	
	
	
	
}
