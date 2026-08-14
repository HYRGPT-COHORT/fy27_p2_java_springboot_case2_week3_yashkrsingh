package com.deloitte.entity;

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
@Table(name = "users")
public class User {

	@Id
	@TableGenerator(name = "user_id_generator", table = "id_generator", 
	pkColumnName = "gen_name", valueColumnName = "gen_value", 
	pkColumnValue = "user_id", initialValue = 0, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "user_id_generator")
	private long userId;

	private String name;
	private String email;
	private String password;
	private String profile;

	// Role can be mapped as an Enum or kept as a TINYINT (Byte in Java)
	@Enumerated(EnumType.ORDINAL)
	private Role role;

}
