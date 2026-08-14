package com.deloitte.dto;

import java.time.LocalDate;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Issue {
	private long issueId;

    private String summary;
    private String description;
    
    private long project; // References Project ID
    private long assignee; // References User ID
    
    private long createdBy; // References User ID
    
    @Enumerated(EnumType.STRING)
    private Priority priority;
    
    @Enumerated(EnumType.STRING)
    private Status status;
    
    @Enumerated(EnumType.STRING)
    private Type type;
    
    private String tags;
    private String sprint;
    
    private long storyPoint;
    
    private LocalDate createdOn;
    
    private LocalDate lastUpdated;

}
