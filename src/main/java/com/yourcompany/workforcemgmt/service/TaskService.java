package com.yourcompany.workforcemgmt.service;

import java.util.List;

import com.yourcompany.workforcemgmt.dto.CreateTaskRequest;
import com.yourcompany.workforcemgmt.dto.TaskDto;
import com.yourcompany.workforcemgmt.model.Priority;

public interface TaskService {
	TaskDto createTask(CreateTaskRequest request);
	List<TaskDto> getTasksByDateRange(long start, long end);
    List<TaskDto> getTasksByPriority(Priority priority);
    TaskDto updateTaskPriority(Long taskId, Priority priority);
    TaskDto addComment(Long taskId, String comment);
    TaskDto reassignTask(Long taskId, Long newStaffId);
    TaskDto getTaskById(Long taskId);
}
