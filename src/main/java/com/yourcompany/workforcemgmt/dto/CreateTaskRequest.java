package com.yourcompany.workforcemgmt.dto;


import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yourcompany.workforcemgmt.model.Priority;
import lombok.Data;
@Data
public class CreateTaskRequest {	

	 private String title;

	 @JsonFormat(pattern = "dd/MM/yyyy")
	 private LocalDate startDate;

	 @JsonFormat(pattern = "dd/MM/yyyy")
	 private LocalDate dueDate;
	 private Long staffId;
	 private Priority priority;
	 
}
