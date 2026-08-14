package com.deloitte.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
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
@Table(name = "project")
public class Project {
	
	@Id
	@TableGenerator(name = "project_id_generator", table = "id_generator", 
	pkColumnName = "gen_name", valueColumnName = "gen_value", 
	pkColumnValue = "project_id", initialValue = 0, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "project_id_generator")
	private long projectId;

    private String projectName;

    private long projectOwner; // References User ID

    private LocalDate startDate;

    private LocalDate endDate;

}
