package com.deloitte.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "issue")
public class Issue {
	
	@Id
	@TableGenerator(
			name = "issue_id_generator",
			table = "id_generator",
			pkColumnName = "gen_name",
			valueColumnName = "gen_value",
			pkColumnValue = "issue_id",
			allocationSize = 1
	)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "issue_id_generator")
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
