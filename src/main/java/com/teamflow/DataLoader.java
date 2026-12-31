package com.teamflow;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

import com.teamflow.entity.Department;
import com.teamflow.entity.User;
import com.teamflow.repository.DepartmentRepository;
import com.teamflow.repository.UserRepository;

@Controller
public class DataLoader implements CommandLineRunner{
	private final UserRepository userRepository;
	
	private final DepartmentRepository departmentRepository;
	
	public DataLoader(UserRepository userRepository, DepartmentRepository departmentRepository) {
		this.userRepository = userRepository;
		this.departmentRepository = departmentRepository;
	}
	

@Override
public void run(String... args) throws Exception {
	
//	Department department = new Department();
//	department.setName("Development");
//	department.setDescription("Software Development Team");
//	
//	User user1 =new User();
//	user1.setFirstName("Pankaj");
//	user1.setLastName("Mane");
//	user1.setEmail("pankaj@gmail.com");
//    user1.setPassword("123456");
//
//    User user2 = new User();
//    user2.setFirstName("Rahul");
//    user2.setLastName("Patil");
//    user2.setEmail("rahul@gmail.com");
//    user2.setPassword("123456");
//	
//    department.addUser(user1);
//    department.addUser(user2);
//    
//    departmentRepository.save(department);
	
}
}
