package com.yourcompany.workforcemgmt.service;

import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

import com.yourcompany.workforcemgmt.Exception.TaskNotFoundException;
import com.yourcompany.workforcemgmt.dto.CreateTaskRequest;
import com.yourcompany.workforcemgmt.dto.TaskDto;
import com.yourcompany.workforcemgmt.model.Priority;
import com.yourcompany.workforcemgmt.model.Task;
import com.yourcompany.workforcemgmt.model.TaskStatus;

@Service
public class TaskServiceImpl implements TaskService {

    private final Map<Long, Task> store = new HashMap<>();
    private long idCounter = 1;
	
	@Override
	public TaskDto createTask(CreateTaskRequest request) {		
		
		Task task = new Task();
	    task.setId(idCounter++);
	    task.setTitle(request.getTitle());

	    // Convert LocalDate to epoch milliseconds
	    long startMillis = request.getStartDate()
	            .atStartOfDay(ZoneId.systemDefault())
	            .toInstant()
	            .toEpochMilli();
	    long dueMillis = request.getDueDate()
	            .atStartOfDay(ZoneId.systemDefault())
	            .toInstant()
	            .toEpochMilli();

	    task.setStartDate(startMillis);
	    task.setDueDate(dueMillis);
	    task.setStaffId(request.getStaffId());
	    task.setStatus(TaskStatus.ACTIVE);
	    task.setPriority(request.getPriority());
	    task.setComments(new ArrayList<>());
	    task.setActivityLog(new ArrayList<>(List.of("Task created")));
	    store.put(task.getId(), task);
	    return toDto(task);
	}
//<<-------------------------------------------------------------------------->>	
	@Override
	public List<TaskDto> getTasksByDateRange(long start, long end) {
		
		  return store.values().stream()
				 // BUG 2 FIXED HERE
			        .filter(task -> task.getStatus() != TaskStatus.CANCELLED)  // only non-cancelled
			        .filter(task -> (task.getStartDate() >= start && task.getStartDate() <= end)
			                || (task.getStartDate() < start && task.getStatus() == TaskStatus.ACTIVE))
			        .map(this::toDto)
			        .collect(Collectors.toList());
	}	
//<<-------------------------------------------------------------------------->>	
	@Override
	public List<TaskDto> getTasksByPriority(Priority priority) {
		
		return store.values().stream()
                .filter(task -> task.getPriority() == priority)
                .map(this::toDto)
                .collect(Collectors.toList());
	}
//<<-------------------------------------------------------------------------->>	
	@Override
	public TaskDto updateTaskPriority(Long taskId, Priority priority) {
		
		Task task = store.get(taskId);
        if (task == null) throw new RuntimeException("Task not found");
        task.setPriority(priority);
        task.getActivityLog().add("Priority updated to " + priority);
        return toDto(task);
	}	
//<<-------------------------------------------------------------------------->>
	@Override
	public TaskDto addComment(Long taskId, String comment) {
		
		Task task = store.get(taskId);
        //if (task == null) throw new RuntimeException("Task not found");
        if (task == null) throw new TaskNotFoundException(taskId);
        task.getComments().add(comment);
        task.getActivityLog().add("Comment added: " + comment);
        return toDto(task);
	}
//<<-------------------------------------------------------------------------->>	
	@Override
	public TaskDto reassignTask(Long taskId, Long newStaffId) {		
		Task task = store.get(taskId);
		if (task == null) throw new TaskNotFoundException(taskId);      
		//BUG 1 FIXED HERE
		task.setStatus(TaskStatus.CANCELLED);       //Old task marked as CANCELLED
        
        Task newTask = new Task();
        newTask.setId(idCounter++);
        newTask.setTitle(task.getTitle());
        newTask.setStartDate(System.currentTimeMillis());
        newTask.setDueDate(task.getDueDate());
        newTask.setStaffId(newStaffId);                   // assign new staff
        newTask.setPriority(task.getPriority());
        newTask.setStatus(TaskStatus.ACTIVE);
        newTask.setComments(new ArrayList<>());
        newTask.setActivityLog(new ArrayList<>(List.of("Task reassigned from ID " + taskId)));
        store.put(newTask.getId(), newTask);
        return toDto(newTask);
	}
//<<-------------------------------------------------------------------------->>	
	@Override
	public TaskDto getTaskById(Long taskId) {
		// TODO Auto-generated method stub
		Task task = store.get(taskId);
        if (task == null) throw new RuntimeException("Task not found");
        return toDto(task);
		
	}
	public TaskDto toDto(Task task) {
		  TaskDto dto = new TaskDto();
		    dto.setId(task.getId());
		    dto.setTitle(task.getTitle());
		    dto.setStartDate(Instant.ofEpochMilli(task.getStartDate()).atZone(ZoneId.systemDefault()).toLocalDate());
		    dto.setDueDate(Instant.ofEpochMilli(task.getDueDate()).atZone(ZoneId.systemDefault()).toLocalDate());
		    dto.setStaffId(task.getStaffId());
		    dto.setStatus(task.getStatus());
		    dto.setPriority(task.getPriority());
		    dto.setComments(task.getComments());
		    dto.setActivityLog(task.getActivityLog());
		    return dto;
    }	
}
