package com.teamflow.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "departments")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private  String name;
	
	private String description;
	
	@OneToMany(mappedBy = "department",cascade = CascadeType.ALL)
	private List<User> users = new ArrayList<>();
	
	public void addUser(User user) {
		users.add(user);
		user.setDepartment(this);
	}
	
	
}
