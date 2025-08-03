package com.yourcompany.workforcemgmt.model;

import java.util.List;

import lombok.Data;
@Data
public class Task {
	private Long id;
	private String title;
	private Long startDate;
    private Long dueDate;
    private Long staffId;
    private TaskStatus status;
    private Priority priority;	    
    private List<String> comments;	  
    private List<String> activityLog;
}
