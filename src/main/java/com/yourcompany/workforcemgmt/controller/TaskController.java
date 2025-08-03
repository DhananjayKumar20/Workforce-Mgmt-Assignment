package com.yourcompany.workforcemgmt.controller;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.yourcompany.workforcemgmt.dto.CreateTaskRequest;
import com.yourcompany.workforcemgmt.dto.TaskDto;
import com.yourcompany.workforcemgmt.model.Priority;
import com.yourcompany.workforcemgmt.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {
	
	private final TaskService service;
	
	public TaskController(TaskService service) {
		this.service = service;
	}

    @PostMapping("/create")
    public TaskDto create(@RequestBody CreateTaskRequest request) {
        return service.createTask(request);
    }

    @GetMapping("/by-date")
    public List<TaskDto> byDate(@RequestParam String start, @RequestParam String end) {
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate startDate = LocalDate.parse(start, formatter);
        LocalDate endDate = LocalDate.parse(end, formatter);

        long startMillis = startDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long endMillis = endDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();

        return service.getTasksByDateRange(startMillis, endMillis);
    }

    @GetMapping("/priority/{level}")
    public List<TaskDto> byPriority(@PathVariable Priority level) {
        return service.getTasksByPriority(level);
    }

    @PatchMapping("/{id}/priority")
    public TaskDto updatePriority(@PathVariable Long id, @RequestParam Priority priority) {
        return service.updateTaskPriority(id, priority);
    }

    @PostMapping("/{id}/comment")
    public TaskDto addComment(@PathVariable Long id, @RequestBody String comment) {
        return service.addComment(id, comment);
    }

    @PostMapping("/{id}/reassign")
    public TaskDto reassign(@PathVariable Long id, @RequestParam Long newStaffId) {
        return service.reassignTask(id, newStaffId);
    }

    @GetMapping("/{id}")
    public TaskDto getTaskDetails(@PathVariable Long id) {
        return service.getTaskById(id);
    }

}
