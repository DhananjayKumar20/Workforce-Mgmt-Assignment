package com.yourcompany.workforcemgmt.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yourcompany.workforcemgmt.model.Priority;
import com.yourcompany.workforcemgmt.model.TaskStatus;

import lombok.Data;
@Data
public class TaskDto {
	private Long id;
    private String title;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate startDate;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dueDate;
    private Long staffId;
    private TaskStatus status;
    private Priority priority;
    private List<String> comments;
    private List<String> activityLog;
}
