package com.example.TaskManagerProject.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.TaskManagerProject.model.Taskmanager;
import com.example.TaskManagerProject.repository.Repo;
@RestController

@CrossOrigin(origins = "http://localhost:5173")
public class Test {

	
	@GetMapping("/test")
	public String test() {
		return " server is working";
	}
	
	@Autowired private Repo r;
	@PowstMapping("/addtasktodb")
	public Taskmanager addtasktodb(@RequestBody Taskmanager task) {
		try {
			
			return r.save(task);
		}catch(Exception e) {
			return null;
		}
		
	}
	
	
	@GetMapping("/tasks")
	public List<Taskmanager> tasks(){
	return r.findAll();
	}
	
	
	@DeleteMapping("/deletetask")
	public String deletetask(@RequestBody  int id) {
		try {
			r.deleteById((long) id);
			return "sucessfull deleted the task";
		}catch(Exception e) {
			return "not deleted in db";
		}
	}
	
	@PostMapping("/EditTaskId")
	public Taskmanager getByidToEditTask(@RequestBody int id) {
	    try {
	        return r.findById((long) id).orElse(null);
	    } catch(Exception e) {
	        return null;
	    }
	}
	
	
	
	@PutMapping("/updatetask")
	public String updateindb(@RequestBody Taskmanager t) {
		try {
			r.save(t);
			return "edit done ";
		}catch(Exception e) {
			return "not updated in db";
		}
	}
	
	@PostMapping("/filtering/{status}")
	public List<Taskmanager> filter(@PathVariable   String status ){
		try {
			return r.findByStatus(status);
		}catch(Exception e) {
			return null;
		}
	}
	
	

}
