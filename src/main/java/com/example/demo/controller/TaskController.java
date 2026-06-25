package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Task;
import com.example.demo.repo.TaskRepository;

@CrossOrigin(origins = "*",value = "*")
@RestController
@RequestMapping("/api")
public class TaskController {

	@Autowired
	private TaskRepository repo;
	
	@GetMapping("/tasks")
	public List<Task> getListOfTasks(){
		 return repo.findAll();
	}
	
	
	@PostMapping("/tasks")
	public Integer createTask(@RequestBody Task task) {
		
		Task created =  repo.save(task);
		return created.getId();
	}
	
	@GetMapping("/tasks/{taskId}")
	public Task getTaskById(@PathVariable("taskId") Integer taskId) {
		
		Optional<Task> task = repo.findById(taskId);
		return task.get();
	}
	
	@DeleteMapping("/tasks/{id}")
	public void deleteTaskById(@PathVariable("id") Integer id) {
		repo.deleteById(id);
	}
	
	
	@PutMapping("/tasks/{taskId}")
	public Task updateById(@PathVariable("taskId") Integer taskId) {
		Task task = repo.findById(taskId).get();
		task.setDescription("completed");
		return repo.save(task);
	}
	
	
}
